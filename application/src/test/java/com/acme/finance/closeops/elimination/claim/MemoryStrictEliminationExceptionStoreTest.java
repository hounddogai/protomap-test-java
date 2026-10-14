package com.acme.finance.closeops.elimination.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictEliminationExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictEliminationExceptionStore store = StrictEliminationExceptionStores.newMemoryStrictEliminationExceptionStore();
        StrictEliminationException item = StrictEliminationExceptions.newStrictEliminationException("code-284", "name-503");
        store.save(item);
        StrictEliminationException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
