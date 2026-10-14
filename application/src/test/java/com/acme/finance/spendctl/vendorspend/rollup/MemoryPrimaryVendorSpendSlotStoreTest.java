package com.acme.finance.spendctl.vendorspend.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryVendorSpendSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryVendorSpendSlotStore store = PrimaryVendorSpendSlotStores.newMemoryPrimaryVendorSpendSlotStore();
        PrimaryVendorSpendSlot item = PrimaryVendorSpendSlots.newPrimaryVendorSpendSlot("code-434", "label-303");
        store.save(item);
        PrimaryVendorSpendSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
