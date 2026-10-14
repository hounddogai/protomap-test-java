package com.acme.finance.spendctl.vendorspend.spendmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultVendorSpendGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultVendorSpendGroupStore store = DefaultVendorSpendGroupStores.newMemoryDefaultVendorSpendGroupStore();
        DefaultVendorSpendGroup item = DefaultVendorSpendGroups.newDefaultVendorSpendGroup("code-909", "name-748");
        store.save(item);
        DefaultVendorSpendGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
