package com.acme.finance.regreport.validation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ValidationEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ValidationEstimate item = ValidationEstimates.newValidationEstimate("code-415", "name-875");
        ValidationEstimateView view = ValidationEstimateViews.toValidationEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ValidationEstimateViews.toValidationEstimateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
