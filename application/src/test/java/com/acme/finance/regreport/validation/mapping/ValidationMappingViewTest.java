package com.acme.finance.regreport.validation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ValidationMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ValidationMapping item = ValidationMappings.newValidationMapping("code-160", "label-343");
        ValidationMappingView view = ValidationMappingViews.toValidationMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ValidationMappingViews.toValidationMappingViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
