package com.acme.finance.regreport.validation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryValidationRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        ValidationRollupStore store = ValidationRollupStores.newMemoryValidationRollupStore();
        ValidationRollup item = ValidationRollups.newValidationRollup("code-138", "name-595");
        store.save(item);
        ValidationRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
