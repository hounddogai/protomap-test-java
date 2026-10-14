package com.acme.finance.fpna.headcountplan.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryHeadcountPlanRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        HeadcountPlanRecordStore store = HeadcountPlanRecordStores.newMemoryHeadcountPlanRecordStore();
        HeadcountPlanRecord item = HeadcountPlanRecords.newHeadcountPlanRecord("code-792", "label-126");
        store.save(item);
        HeadcountPlanRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
