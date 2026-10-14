package com.acme.finance.taxops.taxlot.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxLotBudgetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxLotBudget item = TaxLotBudgets.newTaxLotBudget("code-777", "title-248");
        TaxLotBudgetView view = TaxLotBudgetViews.toTaxLotBudgetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxLotBudgetViews.toTaxLotBudgetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
