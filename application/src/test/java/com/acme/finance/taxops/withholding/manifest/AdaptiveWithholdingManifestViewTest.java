package com.acme.finance.taxops.withholding.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveWithholdingManifestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveWithholdingManifest item = AdaptiveWithholdingManifests.newAdaptiveWithholdingManifest("code-800", "title-738");
        AdaptiveWithholdingManifestView view = AdaptiveWithholdingManifestViews.toAdaptiveWithholdingManifestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveWithholdingManifestViews.toAdaptiveWithholdingManifestViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
