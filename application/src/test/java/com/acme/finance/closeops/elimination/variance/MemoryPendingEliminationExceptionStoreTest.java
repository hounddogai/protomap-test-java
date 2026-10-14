package com.acme.finance.closeops.elimination.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingEliminationExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingEliminationExceptionStore store = PendingEliminationExceptionStores.newMemoryPendingEliminationExceptionStore();
        PendingEliminationException item = PendingEliminationExceptions.newPendingEliminationException("code-721", "title-844");
        store.save(item);
        PendingEliminationException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
