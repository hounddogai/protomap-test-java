package com.acme.finance.fpna.variance.variancemanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackVarianceManifestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackVarianceManifest item = FallbackVarianceManifests.newFallbackVarianceManifest("code-440", "title-301");
        FallbackVarianceManifestView view = FallbackVarianceManifestViews.toFallbackVarianceManifestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackVarianceManifestViews.toFallbackVarianceManifestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
