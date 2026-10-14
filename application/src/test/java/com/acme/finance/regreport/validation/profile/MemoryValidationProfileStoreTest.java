package com.acme.finance.regreport.validation.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryValidationProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        ValidationProfileStore store = ValidationProfileStores.newMemoryValidationProfileStore();
        ValidationProfile item = ValidationProfiles.newValidationProfile("code-316", "name-458");
        store.save(item);
        ValidationProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
