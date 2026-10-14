package com.acme.finance.investor.distribution.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingDistributionRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingDistributionRule item = PendingDistributionRules.newPendingDistributionRule("code-677", "label-832");
        PendingDistributionRuleView view = PendingDistributionRuleViews.toPendingDistributionRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingDistributionRuleViews.toPendingDistributionRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
