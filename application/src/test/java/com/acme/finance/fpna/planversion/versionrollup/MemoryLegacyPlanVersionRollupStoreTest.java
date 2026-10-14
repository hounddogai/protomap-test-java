package com.acme.finance.fpna.planversion.versionrollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyPlanVersionRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyPlanVersionRollupStore store = LegacyPlanVersionRollupStores.newMemoryLegacyPlanVersionRollupStore();
        LegacyPlanVersionRollup item = LegacyPlanVersionRollups.newLegacyPlanVersionRollup("code-188", "name-296");
        store.save(item);
        LegacyPlanVersionRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
