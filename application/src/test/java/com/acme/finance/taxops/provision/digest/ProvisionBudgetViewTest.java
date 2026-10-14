package com.acme.finance.taxops.provision.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ProvisionBudgetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ProvisionBudget item = ProvisionBudgets.newProvisionBudget("code-420", "name-297");
        ProvisionBudgetView view = ProvisionBudgetViews.toProvisionBudgetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ProvisionBudgetViews.toProvisionBudgetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
