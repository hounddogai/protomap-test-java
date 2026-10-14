package com.acme.finance.revrec.performanceobligation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingPerformanceObligationBudgetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingPerformanceObligationBudget item = RollingPerformanceObligationBudgets.newRollingPerformanceObligationBudget("code-610", "name-716");
        RollingPerformanceObligationBudgetView view = RollingPerformanceObligationBudgetViews.toRollingPerformanceObligationBudgetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingPerformanceObligationBudgetViews.toRollingPerformanceObligationBudgetViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
