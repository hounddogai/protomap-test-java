package com.acme.finance.credit.exposure.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalExposureManifestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalExposureManifest item = RegionalExposureManifests.newRegionalExposureManifest("code-835", "label-675");
        RegionalExposureManifestView view = RegionalExposureManifestViews.toRegionalExposureManifestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalExposureManifestViews.toRegionalExposureManifestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
