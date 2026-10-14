package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackVendorSpendSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackVendorSpendSegment item = FallbackVendorSpendSegments.newFallbackVendorSpendSegment("code-644", "label-713");
        FallbackVendorSpendSegmentView view = FallbackVendorSpendSegmentViews.toFallbackVendorSpendSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackVendorSpendSegmentViews.toFallbackVendorSpendSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
