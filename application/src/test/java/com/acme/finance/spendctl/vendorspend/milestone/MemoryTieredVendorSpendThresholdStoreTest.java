package com.acme.finance.spendctl.vendorspend.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredVendorSpendThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredVendorSpendThresholdStore store = TieredVendorSpendThresholdStores.newMemoryTieredVendorSpendThresholdStore();
        TieredVendorSpendThreshold item = TieredVendorSpendThresholds.newTieredVendorSpendThreshold("code-579", "name-729");
        store.save(item);
        TieredVendorSpendThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
