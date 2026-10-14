package com.acme.finance.credit.exposure.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyExposureThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyExposureThreshold item = LegacyExposureThresholds.newLegacyExposureThreshold("code-225", "name-390");
        LegacyExposureThresholdView view = LegacyExposureThresholdViews.toLegacyExposureThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyExposureThresholdViews.toLegacyExposureThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
