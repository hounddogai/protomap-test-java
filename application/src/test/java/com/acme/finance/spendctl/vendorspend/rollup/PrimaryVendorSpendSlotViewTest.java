package com.acme.finance.spendctl.vendorspend.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryVendorSpendSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryVendorSpendSlot item = PrimaryVendorSpendSlots.newPrimaryVendorSpendSlot("code-434", "label-303");
        PrimaryVendorSpendSlotView view = PrimaryVendorSpendSlotViews.toPrimaryVendorSpendSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryVendorSpendSlotViews.toPrimaryVendorSpendSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
