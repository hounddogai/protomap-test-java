package com.acme.finance.fpna.planversion.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalPlanVersionPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalPlanVersionPreferenceStore store = GlobalPlanVersionPreferenceStores.newMemoryGlobalPlanVersionPreferenceStore();
        GlobalPlanVersionPreference item = GlobalPlanVersionPreferences.newGlobalPlanVersionPreference("code-779", "name-622");
        store.save(item);
        GlobalPlanVersionPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
