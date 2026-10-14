package com.acme.finance.fpna.driver.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DriverManifestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DriverManifest item = DriverManifests.newDriverManifest("code-678", "name-334");
        DriverManifestView view = DriverManifestViews.toDriverManifestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DriverManifestViews.toDriverManifestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
