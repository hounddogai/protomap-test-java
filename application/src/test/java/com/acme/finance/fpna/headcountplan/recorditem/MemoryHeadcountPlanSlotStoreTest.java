package com.acme.finance.fpna.headcountplan.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryHeadcountPlanSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        HeadcountPlanSlotStore store = HeadcountPlanSlotStores.newMemoryHeadcountPlanSlotStore();
        HeadcountPlanSlot item = HeadcountPlanSlots.newHeadcountPlanSlot("code-351", "title-359");
        store.save(item);
        HeadcountPlanSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
