package com.acme.finance.regreport.validation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryValidationBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        ValidationBundleStore store = ValidationBundleStores.newMemoryValidationBundleStore();
        ValidationBundle item = ValidationBundles.newValidationBundle("code-775", "name-424");
        store.save(item);
        ValidationBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
