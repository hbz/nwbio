package org.lobid.gnd.ui;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import org.assertj.core.api.Condition;
import org.htmlunit.html.DomAttr;
import org.htmlunit.html.HtmlAnchor;
import org.htmlunit.html.HtmlButton;
import org.htmlunit.html.HtmlInput;
import org.htmlunit.html.HtmlListItem;
import org.htmlunit.html.HtmlPage;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/* Tests for the `/search` results page */
public class SearchTests extends HtmlPageTests {

    private static final String SEARCH = "/search";

    @ParameterizedTest
    @ValueSource(strings = {DEVELOPMENT})
    public void testTrailingSlashSearch(String baseUrl) throws IOException {
        String searchPageText = pageFor(baseUrl, SEARCH + "/").asNormalizedText();
        assertThat(searchPageText).contains("Treffer, zeige 1 bis 10");
    }

    @ParameterizedTest
    @ValueSource(strings = {DEVELOPMENT})
    public void testLocationSearch(String baseUrl) throws IOException {
        // longest polygon, requires `-Dakka.http.parsing.max-uri-length=4k` in lobid-gnd API server
        String location =
                "Hochsauerlandkreis|u1nm1x u1nm1x u1nm4r u1nm4m u1nm4k u1nm4t u1nm4e u1nm56 u1nm58"
                        + " u1nmh1 u1nmh0 u1nkfv u1nkf7 u1nkf6 u1nkfb u1nkdy u1nkej u1nkdf u1nke6"
                        + " u1nked u1nke8 u1nk7x u1nk7q u1nk7s u1nk77 u1nk6g u1nk67 u1nk32 u1nk34"
                        + " u1nk34 u1nk2f u1nk2g u1nk27 u1nhrd u1nhr3 u1nhq8 u1nhmb u1nhm8 u1nhjr"
                        + " u1nhjw u1nhjt u1nhjm u1nhjj u1nhj5 u1nhhg u1nhhf u1nhhd u1nhh1 u1nhh0"
                        + " u1n5gz u1n5gv u1n5ge u1n5fb u1n5dw u1n5eh u1n5e6 u1n5e9 u1n5ec u1n5s6"
                        + " u1n5s7 u1n5s7 u1n5tt u1n5ty u1n5ty u1n5wq u1n5wk u1n5wg u1n5w9 u1n5qu"
                        + " u1n5rd u1n5r3 u1n5r0 u1n5pj u1n5pk u1n5nf u1n5nc u1n4yr u1n4yr u1n4vu"
                        + " u1n4y1 u1n4y3 u1n4y2 u1n4vb u1n4sv u1n4ew u1n4dw u1n4f3 u1n4f1 u1n4cf"
                        + " u1n4ce u1n4cs u1n4cn u1n4cp u1n4bw u1n4bw u1n4bm u1n4bk u1jfzy u1jfzh"
                        + " u1jfwr u1jfwr u1jfwj u1jftv u1jftm u1jftj u1jfsy u1jfsr u1jfey u1jfer"
                        + " u1jfg8 u1jfg1 u1jfg4 u1jffg u1jffd u1jffd u1jff6 u1jffe u1jff7 u1jffs"
                        + " u1jffk u1jffm u1jffn u1jffn u1jfcz u1jfcz u1jfcv u1jfct u1jfcw u1jfcm"
                        + " u1jfcn u1jg10 u1jg13 u1jg17 u1jg1j u1jg1j u1jg0y u1jg0z u1jg0x u1jg29"
                        + " u1jg23 u1jg27 u1jg27 u1jg2k u1jg2y u1jg2z u1jg2r u1jg80 u1jexb u1jex3"
                        + " u1jex1 u1jerp u1jeqz u1jeqx u1jew8 u1jew8 u1jew3 u1jew2 u1jew0 u1jeqp"
                        + " u1jemz u1jet2 u1jekx u1jekw u1jes2 u1jes8 u1jes0 u1jes4 u1jes7 u1jesh"
                        + " u1jeey u1jeez u1jesn u1jesp u1jesp u1jeez u1jeu0 u1jeu5 u1jegg u1jegu"
                        + " u1jeuh u1jeuq u1jeuw u1jeur u1jsh9 u1jsh5 u1js5g u1jshh u1js5y u1js7b"
                        + " u1js7e u1js7s u1js7t u1js7x u1jse8 u1jsed u1jse6 u1jse7 u1jse7 u1jsem"
                        + " u1jsdz u1jsg0 u1jsg1 u1jsg3 u1jsg6 u1jsg7 u1jsg7 u1jsgk u1jsgv u1jsgv"
                        + " u1jsuh u1jsu4 u1jsuc u1jsv6 u1jsv9 u1jsvf u1jsy4 u1jsy2 u1jswz u1jsxj"
                        + " u1ju8m u1ju8w u1ju8y u1ju8t u1ju9h u1ju9s u1jud4 u1jud8 u1ju6z u1ju6z"
                        + " u1ju6y u1ju7q u1ju7m u1jukq u1jukf u1jum5 u1jum5 u1juqh u1juqk u1juqy"
                        + " u1jurj u1jurw u1jurw u1nh8d u1nh8e u1nh8s u1nh9j u1nhf9 u1nhg1 u1nhg7"
                        + " u1nhgu u1nhgg u1nhu7 u1nhug u1nhv4 u1nhvd u1nhvb u1nhy0 u1nhwr u1nhz1"
                        + " u1nhxq u1nhxt u1nhxz u1nkb7 u1nkcn u1nm10 u1nm0c u1nm0d u1nm07 u1nm0k"
                        + " u1nm0s u1nm0w u1nm0y u1nm0y u1nm1n u1nm1q u1nm1r u1nm32 u1nm1x";
        HtmlPage searchPage =
                pageFor(
                        baseUrl,
                        "search?location=" + URLEncoder.encode(location, StandardCharsets.UTF_8));
        assertThat(searchPage.asNormalizedText())
                .contains("Treffer, zeige 1 bis 10")
                .doesNotContain("Hochsauerlandkreis"); // change to `contains` when facet is added
        HtmlInput searchBox = searchPage.getFirstByXPath("//input[@id='gnd-query']");
        assertThat(searchBox.getValue()).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {DEVELOPMENT})
    public void testSearchForm(String baseUrl) throws IOException {
        HtmlPage searchPage = pageFor(baseUrl, SEARCH);
        HtmlInput searchBox = searchPage.getFirstByXPath("//input[@id='gnd-query']");
        assertThat(searchBox).as("search box should exist").isNotNull();
        HtmlButton searchButton = searchPage.getFirstByXPath("//button[@title='Suchen']");
        assertThat(searchButton).as("search button should exist").isNotNull();
    }

    @ParameterizedTest
    @ValueSource(strings = {DEVELOPMENT})
    public void testSearchFormClear(String baseUrl) throws IOException {
        HtmlPage searchPage = pageFor(baseUrl, SEARCH);
        HtmlInput searchBox = searchPage.getFirstByXPath("//input[@id='gnd-query']");
        searchBox.type("Test");
        assertThat(searchBox.getValue()).isEqualTo("Test");
        HtmlButton clearButton =
                searchPage.getFirstByXPath("//button[contains(@class, 'ui-autocomplete-clear')]");
        clearButton.click();
        assertThat(searchBox.getValue()).as("search box should be empty after clearing").isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {DEVELOPMENT})
    public void testPageSize(String baseUrl) throws IOException {
        assertThat(search("Test", baseUrl))
                .as("page size can be switched, default is 10")
                .is(linkActive("10"))
                .is(linkActiveAfterClick("30"))
                .is(linkActiveAfterClick("50"))
                .is(linkActiveAfterClick("100"));
    }

    @ParameterizedTest
    @ValueSource(strings = {DEVELOPMENT})
    public void testPageLinks(String baseUrl) throws IOException {
        assertThat(search("NRW", baseUrl))
                .as("specific page can be selected, default is 1")
                .is(linkActive("1"))
                .is(linkActiveAfterClick("2"))
                .is(linkActiveAfterClick("3"))
                .is(linkActiveAfterClick("4"))
                .is(linkActiveAfterClick("5"))
                .is(linkActiveAfterClick("6"))
                .is(linkActiveAfterClick("7"))
                .is(linkActiveAfterClick("8"))
                .is(linkActiveAfterClick("9"))
                .is(linkActiveAfterClick("10"));
    }

    @ParameterizedTest
    @ValueSource(strings = {DEVELOPMENT})
    public void testSearchResults(String baseUrl) throws IOException {
        HtmlPage searchPage = search("Pseudo-Albert", baseUrl);
        DomAttr detailsLink =
                searchPage.getFirstByXPath("//a[text()='Albertus, Magnus, Heiliger']/@href");
        assertThat(detailsLink.getValue())
                .as("each result should link to its details page")
                .contains("/118637649");
        String searchResults = searchPage.asNormalizedText();
        assertThat(searchResults)
                .as("the search has main navigation, results, and facets")
                .contains("Treffer pro Seite")
                .contains("Treffer, zeige 1 bis")
                .contains("Ergebnisse eingrenzen");
        assertThat(searchResults)
                .as("the results contains details for each entity")
                .contains("118637649")
                .contains(
                        "Katholischer Theologe",
                        "Bischof",
                        "Philosoph",
                        "Alchemist",
                        "Naturwissenschaftler")
                .contains("1193–1280");
        assertThat(searchResults)
                .as("the facets contain values from the search results")
                .contains("GND-Sachgruppe")
                .contains("Personen zu Philosophie")
                .contains("Ländercode")
                .contains("Deutschland")
                .contains("Beruf oder Beschäftigung");
    }

    @ParameterizedTest
    @ValueSource(strings = {DEVELOPMENT})
    public void testFacetLinks(String baseUrl) throws IOException {
        assertThat(search("Pseudo-Albert", baseUrl))
                .has(
                        linkFor(
                                "Personen zu Natur, Naturwissenschaften allgemein",
                                "gndSubjectCategory.id",
                                "\"https://d-nb.info/standards/vocab/gnd/gnd-sc#18p\""))
                .has(
                        linkFor(
                                "Deutschland (",
                                "geographicAreaCode.id",
                                "\"https://d-nb.info/standards/vocab/gnd/geographic-area-code#XA-DE\""))
                .has(
                        linkFor(
                                "Katholischer Theologe",
                                "professionOrOccupation.id",
                                "\"https://d-nb.info/gnd/4030020-1\""))
                .has(
                        linkFor(
                                "Alchemist",
                                "professionOrOccupation.id",
                                "\"https://d-nb.info/gnd/4212680-0\""))
                .has(
                        linkFor(
                                "Naturwissenschaftler",
                                "professionOrOccupation.id",
                                "\"https://d-nb.info/gnd/4041423-1\""));
    }

    @ParameterizedTest
    @ValueSource(strings = {DEVELOPMENT})
    public void testFacetFilter(String baseUrl) throws IOException {
        HtmlPage searchPage = search("Pseudo-Albert", baseUrl);
        assertThat(searchPage.getByXPath(linksToRemoveFilter()))
                .as("no filter should be set by default")
                .isEmpty();
        searchPage = addAndAssertFilters(searchPage, "Person", 1);
        searchPage = addAndAssertFilters(searchPage, "Philosophie", 2);
        searchPage = addAndAssertFilters(searchPage, "Deutschland (", 3);
        searchPage = addAndAssertFilters(searchPage, "Philosoph", 4);
        searchPage = addAndAssertFilters(searchPage, "Naturwissenschaftler", 5);
        clickAndAssertFilters(searchPage, linksToRemoveFilter(), "remove", 4);
    }

    @ParameterizedTest
    @ValueSource(strings = {DEVELOPMENT})
    public void testAutocomplete(String baseUrl) throws IOException {
        HtmlPage searchPage = pageFor(baseUrl, SEARCH);
        webClient.getOptions().setCssEnabled(false);

        HtmlInput searchBox = searchPage.getFirstByXPath("//input[@id='gnd-query']");
        searchBox.type("Pseudo-Albert");
        webClient.waitForBackgroundJavaScript(1500);
        HtmlListItem suggestion =
                searchPage.getFirstByXPath("//ul[contains(@class, 'ui-autocomplete')]/li");
        assertThat(suggestion.asNormalizedText())
                .as("suggestion should contain details")
                .contains("Albertus, Magnus, Heiliger | 1193–1280")
                .contains("Philosoph; Alchemist; Naturwissenschaftler");

        HtmlPage detailsPage = suggestion.click();
        webClient.waitForBackgroundJavaScript(15);
        assertThat(detailsPage.asNormalizedText())
                .as("details page for selected suggestion should be open: " + detailsPage.getUrl())
                .contains("https://d-nb.info/gnd/118637649")
                .contains("Albertus, de Colonia");
    }

    private HtmlPage search(String searchQuery, String baseUrl) throws IOException {
        HtmlPage searchPage = pageFor(baseUrl, SEARCH);
        HtmlInput searchBox = searchPage.getFirstByXPath("//input[@id='gnd-query']");
        HtmlButton searchButton = searchPage.getFirstByXPath("//button[@title='Suchen']");
        searchBox.type(searchQuery);
        return searchButton.click();
    }

    private Condition<HtmlPage> linkFor(String text, String field, String value) {
        String filterParam = String.format("%s:%s", field, value);
        return new Condition<>(
                page -> hasLink(text, filterParam, page), "link for '%s' with: %s", text, field);
    }

    private boolean hasLink(String text, String filter, HtmlPage page) {
        DomAttr link = page.getFirstByXPath("//a[contains(text(), '" + text + "')]/@href");
        String linkText = URLDecoder.decode(link.getValue(), StandardCharsets.UTF_8);
        assertThat(linkText).contains(String.format("filter=%s", String.format("+(%s)", filter)));
        return true;
    }

    private Condition<HtmlPage> linkActive(String linkText) {
        return new Condition<>(
                page -> isActive(linkPath(linkText), page),
                "parent of '%s' or '%s' itself should be active",
                linkText,
                linkText);
    }

    private Condition<HtmlPage> linkActiveAfterClick(String linkText) {
        return new Condition<>(
                page -> isActiveAfterClick(linkPath(linkText), page),
                "parent of '%s' or '%s' itself should be active",
                linkText,
                linkText);
    }

    private String linkPath(String linkText) {
        return String.format("//a[text()='%s']", linkText);
    }

    private boolean isActive(String linkPath, HtmlPage page) {
        return (page.getFirstByXPath(linkPath + "[contains(@class,'active')]") != null)
                || (page.getFirstByXPath(linkPath + "/parent::*[contains(@class,'active')]")
                        != null);
    }

    private boolean isActiveAfterClick(String linkPath, HtmlPage page) {
        HtmlAnchor link = page.getFirstByXPath(linkPath);
        try {
            HtmlPage clickedPage = link.click();
            return isActive(linkPath, clickedPage);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    private HtmlPage addAndAssertFilters(HtmlPage searchPage, String linkText, int expectedFilters)
            throws IOException {
        String linkPath = String.format("//a[contains(text(), '%s')]", linkText);
        return clickAndAssertFilters(searchPage, linkPath, "add", expectedFilters);
    }

    private String linksToRemoveFilter() {
        return "//span[contains(text(), 'Filter entfernen')]/parent::*";
    }

    private HtmlPage clickAndAssertFilters(
            HtmlPage searchPage, String linkPath, String details, int expectedFilters)
            throws IOException {
        HtmlAnchor link = searchPage.getFirstByXPath(linkPath);
        HtmlPage newPage = link.click();
        assertThat(newPage.getByXPath(linksToRemoveFilter()).size())
                .as("click on %s should %s filter", linkPath, details)
                .isEqualTo(expectedFilters);
        return newPage;
    }
}
