package com.acme.finance.cashmgmt.liquidity.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LiquidityBudgetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LiquidityBudget item = LiquidityBudgets.newLiquidityBudget("code-832", "title-130");
        LiquidityBudgetView view = LiquidityBudgetViews.toLiquidityBudgetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LiquidityBudgetViews.toLiquidityBudgetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
