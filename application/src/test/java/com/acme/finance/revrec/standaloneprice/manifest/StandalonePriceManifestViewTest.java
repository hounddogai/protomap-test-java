package com.acme.finance.revrec.standaloneprice.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StandalonePriceManifestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StandalonePriceManifest item = StandalonePriceManifests.newStandalonePriceManifest("code-961", "title-410");
        StandalonePriceManifestView view = StandalonePriceManifestViews.toStandalonePriceManifestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StandalonePriceManifestViews.toStandalonePriceManifestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
