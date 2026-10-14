package com.acme.finance.spendctl.vendorspend.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredVendorSpendMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredVendorSpendMilestoneStore store = TieredVendorSpendMilestoneStores.newMemoryTieredVendorSpendMilestoneStore();
        TieredVendorSpendMilestone item = TieredVendorSpendMilestones.newTieredVendorSpendMilestone("code-95", "label-468");
        store.save(item);
        TieredVendorSpendMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
