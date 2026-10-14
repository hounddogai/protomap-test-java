package com.acme.finance.regreport.validation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalValidationClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalValidationClaimStore store = GlobalValidationClaimStores.newMemoryGlobalValidationClaimStore();
        GlobalValidationClaim item = GlobalValidationClaims.newGlobalValidationClaim("code-881", "label-307");
        store.save(item);
        GlobalValidationClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
