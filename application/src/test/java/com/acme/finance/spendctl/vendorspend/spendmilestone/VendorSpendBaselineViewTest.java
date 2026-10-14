package com.acme.finance.spendctl.vendorspend.spendmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class VendorSpendBaselineViewTest {
    @Test
    void showsTheStatusInCapitals() {
        VendorSpendBaseline item = VendorSpendBaselines.newVendorSpendBaseline("code-178", "label-334");
        VendorSpendBaselineView view = VendorSpendBaselineViews.toVendorSpendBaselineView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, VendorSpendBaselineViews.toVendorSpendBaselineViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
