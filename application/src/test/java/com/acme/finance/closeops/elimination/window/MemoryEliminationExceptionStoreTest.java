package com.acme.finance.closeops.elimination.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryEliminationExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        EliminationExceptionStore store = EliminationExceptionStores.newMemoryEliminationExceptionStore();
        EliminationException item = EliminationExceptions.newEliminationException("code-503", "name-689");
        store.save(item);
        EliminationException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
