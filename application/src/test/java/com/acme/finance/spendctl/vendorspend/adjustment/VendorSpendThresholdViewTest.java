package com.acme.finance.spendctl.vendorspend.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class VendorSpendThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        VendorSpendThreshold item = VendorSpendThresholds.newVendorSpendThreshold("code-466", "name-513");
        VendorSpendThresholdView view = VendorSpendThresholdViews.toVendorSpendThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, VendorSpendThresholdViews.toVendorSpendThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
