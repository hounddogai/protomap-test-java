package com.acme.finance.taxops.taxlot.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxLotBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxLotBundle item = TaxLotBundles.newTaxLotBundle("code-546", "title-12");
        TaxLotBundleView view = TaxLotBundleViews.toTaxLotBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxLotBundleViews.toTaxLotBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
