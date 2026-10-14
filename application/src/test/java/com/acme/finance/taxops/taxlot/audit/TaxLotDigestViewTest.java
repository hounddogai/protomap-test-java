package com.acme.finance.taxops.taxlot.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxLotDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxLotDigest item = TaxLotDigests.newTaxLotDigest("code-922", "name-553");
        TaxLotDigestView view = TaxLotDigestViews.toTaxLotDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxLotDigestViews.toTaxLotDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
