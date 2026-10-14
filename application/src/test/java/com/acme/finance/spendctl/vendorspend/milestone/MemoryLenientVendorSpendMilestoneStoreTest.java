package com.acme.finance.spendctl.vendorspend.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientVendorSpendMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientVendorSpendMilestoneStore store = LenientVendorSpendMilestoneStores.newMemoryLenientVendorSpendMilestoneStore();
        LenientVendorSpendMilestone item = LenientVendorSpendMilestones.newLenientVendorSpendMilestone("code-525", "name-609");
        store.save(item);
        LenientVendorSpendMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
