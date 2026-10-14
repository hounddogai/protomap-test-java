package com.acme.finance.spendctl.vendorspend.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVendorSpendVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        VendorSpendVarianceStore store = VendorSpendVarianceStores.newMemoryVendorSpendVarianceStore();
        VendorSpendVariance item = VendorSpendVariances.newVendorSpendVariance("code-418", "name-461");
        store.save(item);
        VendorSpendVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
