package com.acme.finance.fpna.planversion.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPlanVersionRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        PlanVersionRecordStore store = PlanVersionRecordStores.newMemoryPlanVersionRecordStore();
        PlanVersionRecord item = PlanVersionRecords.newPlanVersionRecord("code-895", "title-336");
        store.save(item);
        PlanVersionRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
