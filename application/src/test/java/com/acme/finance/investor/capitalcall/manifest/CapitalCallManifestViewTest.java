package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CapitalCallManifestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CapitalCallManifest item = CapitalCallManifests.newCapitalCallManifest("code-248", "name-998");
        CapitalCallManifestView view = CapitalCallManifestViews.toCapitalCallManifestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CapitalCallManifestViews.toCapitalCallManifestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
