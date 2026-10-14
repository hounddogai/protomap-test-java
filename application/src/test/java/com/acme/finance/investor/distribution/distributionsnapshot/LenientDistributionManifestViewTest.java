package com.acme.finance.investor.distribution.distributionsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientDistributionManifestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientDistributionManifest item = LenientDistributionManifests.newLenientDistributionManifest("code-689", "title-617");
        LenientDistributionManifestView view = LenientDistributionManifestViews.toLenientDistributionManifestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientDistributionManifestViews.toLenientDistributionManifestViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
