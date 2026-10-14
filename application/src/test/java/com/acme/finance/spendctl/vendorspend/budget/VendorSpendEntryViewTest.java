package com.acme.finance.spendctl.vendorspend.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class VendorSpendEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        VendorSpendEntry item = VendorSpendEntries.newVendorSpendEntry("code-738", "label-677");
        VendorSpendEntryView view = VendorSpendEntryViews.toVendorSpendEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, VendorSpendEntryViews.toVendorSpendEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
