package com.acme.finance.regreport.filing.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingVarianceStore store = FilingVarianceStores.newMemoryFilingVarianceStore();
        FilingVariance item = FilingVariances.newFilingVariance("code-907", "name-174");
        store.save(item);
        FilingVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
