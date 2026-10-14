package com.acme.finance.investor.capitalcall.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveCapitalCallBudgetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveCapitalCallBudget item = AdaptiveCapitalCallBudgets.newAdaptiveCapitalCallBudget("code-505", "name-142");
        AdaptiveCapitalCallBudgetView view = AdaptiveCapitalCallBudgetViews.toAdaptiveCapitalCallBudgetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveCapitalCallBudgetViews.toAdaptiveCapitalCallBudgetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
