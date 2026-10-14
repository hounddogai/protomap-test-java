package com.acme.finance.fpna.variance.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualVarianceManifestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualVarianceManifest item = ManualVarianceManifests.newManualVarianceManifest("code-420", "name-519");
        ManualVarianceManifestView view = ManualVarianceManifestViews.toManualVarianceManifestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualVarianceManifestViews.toManualVarianceManifestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
