package com.acme.finance.fpna.driver.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedDriverVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedDriverVarianceStore store = CappedDriverVarianceStores.newMemoryCappedDriverVarianceStore();
        CappedDriverVariance item = CappedDriverVariances.newCappedDriverVariance("code-393", "label-773");
        store.save(item);
        CappedDriverVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
