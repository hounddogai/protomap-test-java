package com.acme.finance.spendctl.vendorspend.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualVendorSpendThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualVendorSpendThreshold item = ManualVendorSpendThresholds.newManualVendorSpendThreshold("code-509", "name-938");
        ManualVendorSpendThresholdView view = ManualVendorSpendThresholdViews.toManualVendorSpendThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualVendorSpendThresholdViews.toManualVendorSpendThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
