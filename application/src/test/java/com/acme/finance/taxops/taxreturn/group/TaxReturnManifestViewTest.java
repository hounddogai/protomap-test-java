package com.acme.finance.taxops.taxreturn.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxReturnManifestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxReturnManifest item = TaxReturnManifests.newTaxReturnManifest("code-871", "name-280");
        TaxReturnManifestView view = TaxReturnManifestViews.toTaxReturnManifestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxReturnManifestViews.toTaxReturnManifestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
