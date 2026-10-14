package com.acme.finance.leasing.lease.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryLeaseBudgetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryLeaseBudget item = PrimaryLeaseBudgets.newPrimaryLeaseBudget("code-308", "title-48");
        PrimaryLeaseBudgetView view = PrimaryLeaseBudgetViews.toPrimaryLeaseBudgetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryLeaseBudgetViews.toPrimaryLeaseBudgetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
