package com.acme.finance.spendctl.vendorspend.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryVendorSpendRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryVendorSpendRollupStore store = PrimaryVendorSpendRollupStores.newMemoryPrimaryVendorSpendRollupStore();
        PrimaryVendorSpendRollup item = PrimaryVendorSpendRollups.newPrimaryVendorSpendRollup("code-524", "label-115");
        store.save(item);
        PrimaryVendorSpendRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
