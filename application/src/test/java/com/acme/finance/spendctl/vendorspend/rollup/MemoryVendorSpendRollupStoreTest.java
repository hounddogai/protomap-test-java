package com.acme.finance.spendctl.vendorspend.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVendorSpendRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        VendorSpendRollupStore store = VendorSpendRollupStores.newMemoryVendorSpendRollupStore();
        VendorSpendRollup item = VendorSpendRollups.newVendorSpendRollup("code-382", "name-382");
        store.save(item);
        VendorSpendRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
