package com.acme.finance.leasing.rightofuse.usetier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RightOfUseBudgetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RightOfUseBudget item = RightOfUseBudgets.newRightOfUseBudget("code-737", "title-256");
        RightOfUseBudgetView view = RightOfUseBudgetViews.toRightOfUseBudgetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RightOfUseBudgetViews.toRightOfUseBudgetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
