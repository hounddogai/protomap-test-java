package com.acme.finance.fpna.variance.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyVarianceTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyVarianceTargetStore store = LegacyVarianceTargetStores.newMemoryLegacyVarianceTargetStore();
        LegacyVarianceTarget item = LegacyVarianceTargets.newLegacyVarianceTarget("code-830", "name-956");
        store.save(item);
        LegacyVarianceTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
