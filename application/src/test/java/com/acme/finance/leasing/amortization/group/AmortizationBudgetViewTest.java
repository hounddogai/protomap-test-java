package com.acme.finance.leasing.amortization.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AmortizationBudgetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AmortizationBudget item = AmortizationBudgets.newAmortizationBudget("code-22", "name-54");
        AmortizationBudgetView view = AmortizationBudgetViews.toAmortizationBudgetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AmortizationBudgetViews.toAmortizationBudgetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
