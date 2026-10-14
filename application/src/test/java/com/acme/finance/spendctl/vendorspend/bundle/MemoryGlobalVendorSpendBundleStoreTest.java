package com.acme.finance.spendctl.vendorspend.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalVendorSpendBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalVendorSpendBundleStore store = GlobalVendorSpendBundleStores.newMemoryGlobalVendorSpendBundleStore();
        GlobalVendorSpendBundle item = GlobalVendorSpendBundles.newGlobalVendorSpendBundle("code-615", "title-560");
        store.save(item);
        GlobalVendorSpendBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
