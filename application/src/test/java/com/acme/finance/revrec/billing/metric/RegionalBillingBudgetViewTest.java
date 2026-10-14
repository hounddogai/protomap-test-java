package com.acme.finance.revrec.billing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalBillingBudgetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalBillingBudget item = RegionalBillingBudgets.newRegionalBillingBudget("code-815", "title-394");
        RegionalBillingBudgetView view = RegionalBillingBudgetViews.toRegionalBillingBudgetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalBillingBudgetViews.toRegionalBillingBudgetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
