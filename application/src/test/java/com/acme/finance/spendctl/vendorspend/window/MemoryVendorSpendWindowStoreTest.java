package com.acme.finance.spendctl.vendorspend.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVendorSpendWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        VendorSpendWindowStore store = VendorSpendWindowStores.newMemoryVendorSpendWindowStore();
        VendorSpendWindow item = VendorSpendWindows.newVendorSpendWindow("code-427", "title-441");
        store.save(item);
        VendorSpendWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
