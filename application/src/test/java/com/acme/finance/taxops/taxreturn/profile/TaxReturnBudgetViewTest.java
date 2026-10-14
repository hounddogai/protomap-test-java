package com.acme.finance.taxops.taxreturn.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxReturnBudgetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxReturnBudget item = TaxReturnBudgets.newTaxReturnBudget("code-904", "title-79");
        TaxReturnBudgetView view = TaxReturnBudgetViews.toTaxReturnBudgetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxReturnBudgetViews.toTaxReturnBudgetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
