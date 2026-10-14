package com.acme.finance.fpna.variance.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class VarianceManifestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        VarianceManifest item = VarianceManifests.newVarianceManifest("code-241", "label-851");
        VarianceManifestView view = VarianceManifestViews.toVarianceManifestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, VarianceManifestViews.toVarianceManifestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
