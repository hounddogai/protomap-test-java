package com.acme.finance.spendctl.vendorspend.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedVendorSpendOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedVendorSpendOverride item = BatchedVendorSpendOverrides.newBatchedVendorSpendOverride("code-405", "name-254");
        BatchedVendorSpendOverrideView view = BatchedVendorSpendOverrideViews.toBatchedVendorSpendOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedVendorSpendOverrideViews.toBatchedVendorSpendOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
