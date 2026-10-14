package com.acme.finance.regreport.validation.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryValidationVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        ValidationVarianceStore store = ValidationVarianceStores.newMemoryValidationVarianceStore();
        ValidationVariance item = ValidationVariances.newValidationVariance("code-183", "label-63");
        store.save(item);
        ValidationVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
