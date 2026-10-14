package com.acme.finance.regreport.filing.filingsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingFilingRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingFilingRule item = PendingFilingRules.newPendingFilingRule("code-85", "title-197");
        PendingFilingRuleView view = PendingFilingRuleViews.toPendingFilingRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingFilingRuleViews.toPendingFilingRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
