package com.acme.finance.spendctl.vendorspend.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVendorSpendTierStoreTest {
    @Test
    void findsWhatItSaved() {
        VendorSpendTierStore store = VendorSpendTierStores.newMemoryVendorSpendTierStore();
        VendorSpendTier item = VendorSpendTiers.newVendorSpendTier("code-192", "title-312");
        store.save(item);
        VendorSpendTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
