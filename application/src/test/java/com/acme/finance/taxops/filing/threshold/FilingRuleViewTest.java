package com.acme.finance.taxops.filing.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FilingRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FilingRule item = FilingRules.newFilingRule("code-944", "label-311");
        FilingRuleView view = FilingRuleViews.toFilingRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FilingRuleViews.toFilingRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
