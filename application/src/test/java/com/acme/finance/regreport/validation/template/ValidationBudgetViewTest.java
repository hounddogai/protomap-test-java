package com.acme.finance.regreport.validation.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ValidationBudgetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ValidationBudget item = ValidationBudgets.newValidationBudget("code-146", "label-345");
        ValidationBudgetView view = ValidationBudgetViews.toValidationBudgetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ValidationBudgetViews.toValidationBudgetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
