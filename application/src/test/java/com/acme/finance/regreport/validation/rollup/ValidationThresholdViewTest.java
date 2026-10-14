package com.acme.finance.regreport.validation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ValidationThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ValidationThreshold item = ValidationThresholds.newValidationThreshold("code-593", "label-381");
        ValidationThresholdView view = ValidationThresholdViews.toValidationThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ValidationThresholdViews.toValidationThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
