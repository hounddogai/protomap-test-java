package com.acme.finance.investor.distribution.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredDistributionBudgetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredDistributionBudget item = TieredDistributionBudgets.newTieredDistributionBudget("code-925", "name-422");
        TieredDistributionBudgetView view = TieredDistributionBudgetViews.toTieredDistributionBudgetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredDistributionBudgetViews.toTieredDistributionBudgetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
