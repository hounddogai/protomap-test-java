package com.acme.finance.fpna.headcountplan.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalHeadcountPlanItemStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalHeadcountPlanItemStore store = RegionalHeadcountPlanItemStores.newMemoryRegionalHeadcountPlanItemStore();
        RegionalHeadcountPlanItem item = RegionalHeadcountPlanItems.newRegionalHeadcountPlanItem("code-888", "label-72");
        store.save(item);
        RegionalHeadcountPlanItem found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
