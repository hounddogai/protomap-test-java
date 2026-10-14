package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PerformanceObligationManifestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PerformanceObligationManifest item = PerformanceObligationManifests.newPerformanceObligationManifest("code-358", "name-256");
        PerformanceObligationManifestView view = PerformanceObligationManifestViews.toPerformanceObligationManifestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PerformanceObligationManifestViews.toPerformanceObligationManifestViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
