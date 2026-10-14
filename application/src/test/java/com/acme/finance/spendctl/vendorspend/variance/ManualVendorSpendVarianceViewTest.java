package com.acme.finance.spendctl.vendorspend.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualVendorSpendVarianceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualVendorSpendVariance item = ManualVendorSpendVariances.newManualVendorSpendVariance("code-276", "title-390");
        ManualVendorSpendVarianceView view = ManualVendorSpendVarianceViews.toManualVendorSpendVarianceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualVendorSpendVarianceViews.toManualVendorSpendVarianceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
