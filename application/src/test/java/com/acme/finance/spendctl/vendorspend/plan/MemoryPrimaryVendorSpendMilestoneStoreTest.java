package com.acme.finance.spendctl.vendorspend.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryVendorSpendMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryVendorSpendMilestoneStore store = PrimaryVendorSpendMilestoneStores.newMemoryPrimaryVendorSpendMilestoneStore();
        PrimaryVendorSpendMilestone item = PrimaryVendorSpendMilestones.newPrimaryVendorSpendMilestone("code-904", "label-507");
        store.save(item);
        PrimaryVendorSpendMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
