package com.acme.finance.closeops.consolidation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryConsolidationExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        ConsolidationExceptionStore store = ConsolidationExceptionStores.newMemoryConsolidationExceptionStore();
        ConsolidationException item = ConsolidationExceptions.newConsolidationException("code-625", "label-130");
        store.save(item);
        ConsolidationException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
