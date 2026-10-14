package com.acme.finance.spendctl.vendorspend.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryVendorSpendRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryVendorSpendRollup item = PrimaryVendorSpendRollups.newPrimaryVendorSpendRollup("code-524", "label-115");
        PrimaryVendorSpendRollupView view = PrimaryVendorSpendRollupViews.toPrimaryVendorSpendRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryVendorSpendRollupViews.toPrimaryVendorSpendRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
