package com.acme.finance.spendctl.vendorspend.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalVendorSpendThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalVendorSpendThresholdStore store = GlobalVendorSpendThresholdStores.newMemoryGlobalVendorSpendThresholdStore();
        GlobalVendorSpendThreshold item = GlobalVendorSpendThresholds.newGlobalVendorSpendThreshold("code-12", "label-256");
        store.save(item);
        GlobalVendorSpendThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
