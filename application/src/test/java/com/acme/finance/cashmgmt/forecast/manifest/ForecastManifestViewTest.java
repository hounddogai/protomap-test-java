package com.acme.finance.cashmgmt.forecast.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ForecastManifestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ForecastManifest item = ForecastManifests.newForecastManifest("code-238", "name-953");
        ForecastManifestView view = ForecastManifestViews.toForecastManifestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ForecastManifestViews.toForecastManifestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
