package com.acme.finance.spendctl.vendorspend.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalVendorSpendLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalVendorSpendLedger item = RegionalVendorSpendLedgers.newRegionalVendorSpendLedger("code-713", "name-423");
        RegionalVendorSpendLedgerView view = RegionalVendorSpendLedgerViews.toRegionalVendorSpendLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalVendorSpendLedgerViews.toRegionalVendorSpendLedgerViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
