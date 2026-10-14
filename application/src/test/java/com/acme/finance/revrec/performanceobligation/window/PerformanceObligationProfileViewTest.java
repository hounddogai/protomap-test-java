package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PerformanceObligationProfileViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PerformanceObligationProfile item = PerformanceObligationProfiles.newPerformanceObligationProfile("code-554", "title-886");
        PerformanceObligationProfileView view = PerformanceObligationProfileViews.toPerformanceObligationProfileView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PerformanceObligationProfileViews.toPerformanceObligationProfileViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
