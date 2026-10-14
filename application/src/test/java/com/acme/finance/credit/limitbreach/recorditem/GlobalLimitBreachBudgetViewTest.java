package com.acme.finance.credit.limitbreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalLimitBreachBudgetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalLimitBreachBudget item = GlobalLimitBreachBudgets.newGlobalLimitBreachBudget("code-342", "name-697");
        GlobalLimitBreachBudgetView view = GlobalLimitBreachBudgetViews.toGlobalLimitBreachBudgetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalLimitBreachBudgetViews.toGlobalLimitBreachBudgetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
