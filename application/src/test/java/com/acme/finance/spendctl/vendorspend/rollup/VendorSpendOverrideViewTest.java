package com.acme.finance.spendctl.vendorspend.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class VendorSpendOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        VendorSpendOverride item = VendorSpendOverrides.newVendorSpendOverride("code-703", "name-476");
        VendorSpendOverrideView view = VendorSpendOverrideViews.toVendorSpendOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, VendorSpendOverrideViews.toVendorSpendOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
