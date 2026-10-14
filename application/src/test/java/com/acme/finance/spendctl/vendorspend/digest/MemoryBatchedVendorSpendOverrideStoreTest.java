package com.acme.finance.spendctl.vendorspend.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedVendorSpendOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedVendorSpendOverrideStore store = BatchedVendorSpendOverrideStores.newMemoryBatchedVendorSpendOverrideStore();
        BatchedVendorSpendOverride item = BatchedVendorSpendOverrides.newBatchedVendorSpendOverride("code-405", "name-254");
        store.save(item);
        BatchedVendorSpendOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
