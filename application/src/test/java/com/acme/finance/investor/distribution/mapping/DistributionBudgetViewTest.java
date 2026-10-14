package com.acme.finance.investor.distribution.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DistributionBudgetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DistributionBudget item = DistributionBudgets.newDistributionBudget("code-460", "name-54");
        DistributionBudgetView view = DistributionBudgetViews.toDistributionBudgetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DistributionBudgetViews.toDistributionBudgetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
