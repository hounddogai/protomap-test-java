package com.acme.finance.regreport.validation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ValidationRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ValidationRollup item = ValidationRollups.newValidationRollup("code-138", "name-595");
        ValidationRollupView view = ValidationRollupViews.toValidationRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ValidationRollupViews.toValidationRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
