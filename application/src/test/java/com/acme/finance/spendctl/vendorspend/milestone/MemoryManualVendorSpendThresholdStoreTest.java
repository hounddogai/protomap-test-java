package com.acme.finance.spendctl.vendorspend.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualVendorSpendThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualVendorSpendThresholdStore store = ManualVendorSpendThresholdStores.newMemoryManualVendorSpendThresholdStore();
        ManualVendorSpendThreshold item = ManualVendorSpendThresholds.newManualVendorSpendThreshold("code-509", "name-938");
        store.save(item);
        ManualVendorSpendThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
