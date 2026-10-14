package com.acme.finance.fpna.headcountplan.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryHeadcountPlanOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        HeadcountPlanOverrideStore store = HeadcountPlanOverrideStores.newMemoryHeadcountPlanOverrideStore();
        HeadcountPlanOverride item = HeadcountPlanOverrides.newHeadcountPlanOverride("code-852", "name-277");
        store.save(item);
        HeadcountPlanOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
