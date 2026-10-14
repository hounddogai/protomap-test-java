package com.acme.finance.revrec.performanceobligation.obligationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientPerformanceObligationProfileViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientPerformanceObligationProfile item = LenientPerformanceObligationProfiles.newLenientPerformanceObligationProfile("code-307", "name-835");
        LenientPerformanceObligationProfileView view = LenientPerformanceObligationProfileViews.toLenientPerformanceObligationProfileView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientPerformanceObligationProfileViews.toLenientPerformanceObligationProfileViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
