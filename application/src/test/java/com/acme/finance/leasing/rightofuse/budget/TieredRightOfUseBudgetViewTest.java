package com.acme.finance.leasing.rightofuse.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredRightOfUseBudgetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredRightOfUseBudget item = TieredRightOfUseBudgets.newTieredRightOfUseBudget("code-905", "title-982");
        TieredRightOfUseBudgetView view = TieredRightOfUseBudgetViews.toTieredRightOfUseBudgetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredRightOfUseBudgetViews.toTieredRightOfUseBudgetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
