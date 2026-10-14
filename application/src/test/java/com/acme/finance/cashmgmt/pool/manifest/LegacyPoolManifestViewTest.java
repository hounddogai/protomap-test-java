package com.acme.finance.cashmgmt.pool.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyPoolManifestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyPoolManifest item = LegacyPoolManifests.newLegacyPoolManifest("code-142", "label-614");
        LegacyPoolManifestView view = LegacyPoolManifestViews.toLegacyPoolManifestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyPoolManifestViews.toLegacyPoolManifestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
