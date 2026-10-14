package com.acme.finance.fpna.headcountplan.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientHeadcountPlanOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientHeadcountPlanOverrideStore store = LenientHeadcountPlanOverrideStores.newMemoryLenientHeadcountPlanOverrideStore();
        LenientHeadcountPlanOverride item = LenientHeadcountPlanOverrides.newLenientHeadcountPlanOverride("code-795", "title-639");
        store.save(item);
        LenientHeadcountPlanOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
