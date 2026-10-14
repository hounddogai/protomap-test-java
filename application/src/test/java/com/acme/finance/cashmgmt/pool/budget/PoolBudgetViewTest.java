package com.acme.finance.cashmgmt.pool.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PoolBudgetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PoolBudget item = PoolBudgets.newPoolBudget("code-787", "label-382");
        PoolBudgetView view = PoolBudgetViews.toPoolBudgetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PoolBudgetViews.toPoolBudgetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
