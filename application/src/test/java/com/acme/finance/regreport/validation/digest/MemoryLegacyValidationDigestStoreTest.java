package com.acme.finance.regreport.validation.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyValidationDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyValidationDigestStore store = LegacyValidationDigestStores.newMemoryLegacyValidationDigestStore();
        LegacyValidationDigest item = LegacyValidationDigests.newLegacyValidationDigest("code-733", "title-80");
        store.save(item);
        LegacyValidationDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
