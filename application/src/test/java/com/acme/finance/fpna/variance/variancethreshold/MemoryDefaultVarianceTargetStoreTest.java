package com.acme.finance.fpna.variance.variancethreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultVarianceTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultVarianceTargetStore store = DefaultVarianceTargetStores.newMemoryDefaultVarianceTargetStore();
        DefaultVarianceTarget item = DefaultVarianceTargets.newDefaultVarianceTarget("code-293", "name-866");
        store.save(item);
        DefaultVarianceTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
