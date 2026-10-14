package com.acme.finance.spendctl.vendorspend.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class VendorSpendVarianceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        VendorSpendVariance item = VendorSpendVariances.newVendorSpendVariance("code-418", "name-461");
        VendorSpendVarianceView view = VendorSpendVarianceViews.toVendorSpendVarianceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, VendorSpendVarianceViews.toVendorSpendVarianceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
