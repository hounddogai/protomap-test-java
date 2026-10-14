package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingHeadcountPlanOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingHeadcountPlanOverrideStore store = RollingHeadcountPlanOverrideStores.newMemoryRollingHeadcountPlanOverrideStore();
        RollingHeadcountPlanOverride item = RollingHeadcountPlanOverrides.newRollingHeadcountPlanOverride("code-197", "title-69");
        store.save(item);
        RollingHeadcountPlanOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
