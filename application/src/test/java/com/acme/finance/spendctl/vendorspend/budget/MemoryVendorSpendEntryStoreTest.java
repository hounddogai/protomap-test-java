package com.acme.finance.spendctl.vendorspend.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVendorSpendEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        VendorSpendEntryStore store = VendorSpendEntryStores.newMemoryVendorSpendEntryStore();
        VendorSpendEntry item = VendorSpendEntries.newVendorSpendEntry("code-738", "label-677");
        store.save(item);
        VendorSpendEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
