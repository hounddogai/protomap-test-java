package com.acme.finance.taxops.filing.filingmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultFilingManifestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultFilingManifest item = DefaultFilingManifests.newDefaultFilingManifest("code-901", "name-890");
        DefaultFilingManifestView view = DefaultFilingManifestViews.toDefaultFilingManifestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultFilingManifestViews.toDefaultFilingManifestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
