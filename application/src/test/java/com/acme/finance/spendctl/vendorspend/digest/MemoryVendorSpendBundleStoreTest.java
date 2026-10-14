package com.acme.finance.spendctl.vendorspend.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVendorSpendBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        VendorSpendBundleStore store = VendorSpendBundleStores.newMemoryVendorSpendBundleStore();
        VendorSpendBundle item = VendorSpendBundles.newVendorSpendBundle("code-929", "name-290");
        store.save(item);
        VendorSpendBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
