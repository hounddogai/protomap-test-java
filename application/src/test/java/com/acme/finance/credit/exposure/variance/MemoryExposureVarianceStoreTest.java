package com.acme.finance.credit.exposure.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryExposureVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        ExposureVarianceStore store = ExposureVarianceStores.newMemoryExposureVarianceStore();
        ExposureVariance item = ExposureVariances.newExposureVariance("code-613", "label-881");
        store.save(item);
        ExposureVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
