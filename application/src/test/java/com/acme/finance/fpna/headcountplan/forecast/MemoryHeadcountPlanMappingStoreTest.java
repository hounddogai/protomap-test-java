package com.acme.finance.fpna.headcountplan.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryHeadcountPlanMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        HeadcountPlanMappingStore store = HeadcountPlanMappingStores.newMemoryHeadcountPlanMappingStore();
        HeadcountPlanMapping item = HeadcountPlanMappings.newHeadcountPlanMapping("code-719", "name-470");
        store.save(item);
        HeadcountPlanMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
