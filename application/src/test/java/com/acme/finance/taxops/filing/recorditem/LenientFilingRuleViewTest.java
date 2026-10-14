package com.acme.finance.taxops.filing.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientFilingRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientFilingRule item = LenientFilingRules.newLenientFilingRule("code-219", "title-190");
        LenientFilingRuleView view = LenientFilingRuleViews.toLenientFilingRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientFilingRuleViews.toLenientFilingRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
