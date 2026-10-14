package com.acme.finance.cashmgmt.sweep.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SweepManifestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SweepManifest item = SweepManifests.newSweepManifest("code-448", "title-895");
        SweepManifestView view = SweepManifestViews.toSweepManifestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SweepManifestViews.toSweepManifestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
