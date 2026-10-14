package com.acme.finance.spendctl.policybreach.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PolicyBreachSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PolicyBreachSummary item = PolicyBreachSummaries.newPolicyBreachSummary("code-672", "title-921");
        PolicyBreachSummaryView view = PolicyBreachSummaryViews.toPolicyBreachSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PolicyBreachSummaryViews.toPolicyBreachSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
