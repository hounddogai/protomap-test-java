package com.acme.finance.regreport.validation.validationmapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalValidationDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalValidationDigestStore store = SeasonalValidationDigestStores.newMemorySeasonalValidationDigestStore();
        SeasonalValidationDigest item = SeasonalValidationDigests.newSeasonalValidationDigest("code-823", "name-644");
        store.save(item);
        SeasonalValidationDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
