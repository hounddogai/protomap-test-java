package com.acme.finance.fpna.headcountplan.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryHeadcountPlanVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        HeadcountPlanVarianceStore store = HeadcountPlanVarianceStores.newMemoryHeadcountPlanVarianceStore();
        HeadcountPlanVariance item = HeadcountPlanVariances.newHeadcountPlanVariance("code-491", "label-28");
        store.save(item);
        HeadcountPlanVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
