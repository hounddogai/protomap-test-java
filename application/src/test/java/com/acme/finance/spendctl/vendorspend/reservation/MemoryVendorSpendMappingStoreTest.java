package com.acme.finance.spendctl.vendorspend.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVendorSpendMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        VendorSpendMappingStore store = VendorSpendMappingStores.newMemoryVendorSpendMappingStore();
        VendorSpendMapping item = VendorSpendMappings.newVendorSpendMapping("code-310", "name-563");
        store.save(item);
        VendorSpendMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
