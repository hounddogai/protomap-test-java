package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualHeadcountPlanPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualHeadcountPlanPreferenceStore store = ManualHeadcountPlanPreferenceStores.newMemoryManualHeadcountPlanPreferenceStore();
        ManualHeadcountPlanPreference item = ManualHeadcountPlanPreferences.newManualHeadcountPlanPreference("code-604", "title-179");
        store.save(item);
        ManualHeadcountPlanPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
