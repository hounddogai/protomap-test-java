package com.acme.finance.investor.distribution.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingDistributionManifestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingDistributionManifest item = PendingDistributionManifests.newPendingDistributionManifest("code-17", "title-694");
        PendingDistributionManifestView view = PendingDistributionManifestViews.toPendingDistributionManifestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingDistributionManifestViews.toPendingDistributionManifestViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
