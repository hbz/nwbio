package org.lobid.gnd.ui;

import java.util.Objects;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

/** Applies the {@code app.apiFilter} config value to lobid-gnd API queries. */
@Component
public class ApiFilter {

    @Value("${app.apiFilter:}")
    private String baseFilter;

    /** Applies the base filter to the given query parameters. */
    public MultiValueMap<String, String> applyTo(MultiValueMap<String, String> params) {
        String existingFilter = params.getFirst("filter");
        String mergedFilter = merge(existingFilter);
        if (Objects.equals(mergedFilter, existingFilter)) {
            return params;
        }
        MultiValueMap<String, String> result = new LinkedMultiValueMap<>(params);
        if (mergedFilter != null) {
            result.set("filter", mergedFilter);
        } else {
            result.remove("filter");
        }
        return result;
    }

    /** Merges the base filter into an existing {@code filter} query parameter value, if any. */
    private String merge(String existingFilter) {
        boolean isEnabled = baseFilter != null && !baseFilter.trim().isEmpty();
        String apiFilter = isEnabled ? baseFilter.trim() : null;
        if (apiFilter == null) {
            return existingFilter;
        }
        String existing = existingFilter == null ? "" : existingFilter.trim();
        if (!existing.isEmpty() && existing.contains(apiFilter)) {
            return existing;
        }
        return existing.isEmpty() ? apiFilter : existing + " " + apiFilter;
    }
}
