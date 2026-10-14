package com.acme.finance.regreport.validation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalValidationDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalValidationDigestStore store = GlobalValidationDigestStores.newMemoryGlobalValidationDigestStore();
        GlobalValidationDigest item = GlobalValidationDigests.newGlobalValidationDigest("code-141", "name-551");
        store.save(item);
        GlobalValidationDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
