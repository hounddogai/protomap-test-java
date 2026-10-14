package com.acme.finance.spendctl.vendorspend.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualVendorSpendVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualVendorSpendVarianceStore store = ManualVendorSpendVarianceStores.newMemoryManualVendorSpendVarianceStore();
        ManualVendorSpendVariance item = ManualVendorSpendVariances.newManualVendorSpendVariance("code-276", "title-390");
        store.save(item);
        ManualVendorSpendVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
