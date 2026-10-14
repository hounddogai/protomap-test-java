package com.acme.finance.spendctl.vendorspend.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalVendorSpendThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalVendorSpendThreshold item = GlobalVendorSpendThresholds.newGlobalVendorSpendThreshold("code-12", "label-256");
        GlobalVendorSpendThresholdView view = GlobalVendorSpendThresholdViews.toGlobalVendorSpendThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalVendorSpendThresholdViews.toGlobalVendorSpendThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
