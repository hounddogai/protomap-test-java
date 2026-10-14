package com.acme.finance.spendctl.vendorspend.spendmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVendorSpendBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        VendorSpendBaselineStore store = VendorSpendBaselineStores.newMemoryVendorSpendBaselineStore();
        VendorSpendBaseline item = VendorSpendBaselines.newVendorSpendBaseline("code-178", "label-334");
        store.save(item);
        VendorSpendBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
