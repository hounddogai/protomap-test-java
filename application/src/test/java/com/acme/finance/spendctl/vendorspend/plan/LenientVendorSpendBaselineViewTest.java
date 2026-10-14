package com.acme.finance.spendctl.vendorspend.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientVendorSpendBaselineViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientVendorSpendBaseline item = LenientVendorSpendBaselines.newLenientVendorSpendBaseline("code-666", "label-969");
        LenientVendorSpendBaselineView view = LenientVendorSpendBaselineViews.toLenientVendorSpendBaselineView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientVendorSpendBaselineViews.toLenientVendorSpendBaselineViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
