package com.acme.finance.spendctl.receipt.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryReceiptManifestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryReceiptManifest item = PrimaryReceiptManifests.newPrimaryReceiptManifest("code-624", "label-826");
        PrimaryReceiptManifestView view = PrimaryReceiptManifestViews.toPrimaryReceiptManifestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryReceiptManifestViews.toPrimaryReceiptManifestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
