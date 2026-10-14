package com.acme.finance.leasing.lease.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalLeaseBudgetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalLeaseBudget item = GlobalLeaseBudgets.newGlobalLeaseBudget("code-558", "label-569");
        GlobalLeaseBudgetView view = GlobalLeaseBudgetViews.toGlobalLeaseBudgetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalLeaseBudgetViews.toGlobalLeaseBudgetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
