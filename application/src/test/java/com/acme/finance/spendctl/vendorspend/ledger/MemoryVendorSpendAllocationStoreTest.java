package com.acme.finance.spendctl.vendorspend.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVendorSpendAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        VendorSpendAllocationStore store = VendorSpendAllocationStores.newMemoryVendorSpendAllocationStore();
        VendorSpendAllocation item = VendorSpendAllocations.newVendorSpendAllocation("code-824", "label-388");
        store.save(item);
        VendorSpendAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
