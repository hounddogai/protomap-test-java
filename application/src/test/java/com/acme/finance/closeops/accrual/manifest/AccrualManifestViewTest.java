package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AccrualManifestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AccrualManifest item = AccrualManifests.newAccrualManifest("code-78", "title-774");
        AccrualManifestView view = AccrualManifestViews.toAccrualManifestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AccrualManifestViews.toAccrualManifestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
