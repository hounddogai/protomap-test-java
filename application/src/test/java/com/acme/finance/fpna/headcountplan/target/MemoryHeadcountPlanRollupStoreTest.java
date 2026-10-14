package com.acme.finance.fpna.headcountplan.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryHeadcountPlanRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        HeadcountPlanRollupStore store = HeadcountPlanRollupStores.newMemoryHeadcountPlanRollupStore();
        HeadcountPlanRollup item = HeadcountPlanRollups.newHeadcountPlanRollup("code-847", "label-339");
        store.save(item);
        HeadcountPlanRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
