package com.acme.finance.fpna.variance.variancebundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictVarianceThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictVarianceThresholdStore store = StrictVarianceThresholdStores.newMemoryStrictVarianceThresholdStore();
        StrictVarianceThreshold item = StrictVarianceThresholds.newStrictVarianceThreshold("code-485", "name-974");
        store.save(item);
        StrictVarianceThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
