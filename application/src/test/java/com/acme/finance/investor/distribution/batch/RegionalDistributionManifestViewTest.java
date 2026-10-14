package com.acme.finance.investor.distribution.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalDistributionManifestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalDistributionManifest item = RegionalDistributionManifests.newRegionalDistributionManifest("code-964", "title-934");
        RegionalDistributionManifestView view = RegionalDistributionManifestViews.toRegionalDistributionManifestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalDistributionManifestViews.toRegionalDistributionManifestViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
