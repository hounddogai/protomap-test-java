package com.acme.finance.taxops.taxlot.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackTaxLotBudgetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackTaxLotBudget item = FallbackTaxLotBudgets.newFallbackTaxLotBudget("code-693", "label-36");
        FallbackTaxLotBudgetView view = FallbackTaxLotBudgetViews.toFallbackTaxLotBudgetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackTaxLotBudgetViews.toFallbackTaxLotBudgetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
