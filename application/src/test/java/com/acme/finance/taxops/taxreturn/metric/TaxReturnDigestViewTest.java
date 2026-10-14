package com.acme.finance.taxops.taxreturn.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxReturnDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxReturnDigest item = TaxReturnDigests.newTaxReturnDigest("code-338", "name-13");
        TaxReturnDigestView view = TaxReturnDigestViews.toTaxReturnDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxReturnDigestViews.toTaxReturnDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
