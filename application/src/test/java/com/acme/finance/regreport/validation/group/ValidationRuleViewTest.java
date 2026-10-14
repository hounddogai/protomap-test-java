package com.acme.finance.regreport.validation.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ValidationRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ValidationRule item = ValidationRules.newValidationRule("code-739", "name-635");
        ValidationRuleView view = ValidationRuleViews.toValidationRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ValidationRuleViews.toValidationRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
