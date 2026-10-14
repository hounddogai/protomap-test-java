package com.acme.finance.spendctl.vendorspend.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVendorSpendAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        VendorSpendAdjustmentStore store = VendorSpendAdjustmentStores.newMemoryVendorSpendAdjustmentStore();
        VendorSpendAdjustment item = VendorSpendAdjustments.newVendorSpendAdjustment("code-321", "title-272");
        store.save(item);
        VendorSpendAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
