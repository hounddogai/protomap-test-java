package com.acme.finance.revrec.performanceobligation.obligationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyPerformanceObligationPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyPerformanceObligationPreference item = LegacyPerformanceObligationPreferences.newLegacyPerformanceObligationPreference("code-774", "name-232");
        LegacyPerformanceObligationPreferenceView view = LegacyPerformanceObligationPreferenceViews.toLegacyPerformanceObligationPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyPerformanceObligationPreferenceViews.toLegacyPerformanceObligationPreferenceViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
