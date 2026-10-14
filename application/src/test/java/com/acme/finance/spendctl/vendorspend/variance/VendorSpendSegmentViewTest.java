package com.acme.finance.spendctl.vendorspend.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class VendorSpendSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        VendorSpendSegment item = VendorSpendSegments.newVendorSpendSegment("code-394", "label-112");
        VendorSpendSegmentView view = VendorSpendSegmentViews.toVendorSpendSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, VendorSpendSegmentViews.toVendorSpendSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
