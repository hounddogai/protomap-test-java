package com.acme.finance.spendctl.vendorspend.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class VendorSpendDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        VendorSpendDigest item = VendorSpendDigests.newVendorSpendDigest("code-205", "label-645");
        VendorSpendDigestView view = VendorSpendDigestViews.toVendorSpendDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, VendorSpendDigestViews.toVendorSpendDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
