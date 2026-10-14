package com.acme.finance.regreport.validation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyValidationThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyValidationThreshold item = LegacyValidationThresholds.newLegacyValidationThreshold("code-75", "label-424");
        LegacyValidationThresholdView view = LegacyValidationThresholdViews.toLegacyValidationThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyValidationThresholdViews.toLegacyValidationThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
