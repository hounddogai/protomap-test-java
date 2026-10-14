package com.acme.finance.investor.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyAllocationExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyAllocationExceptionStore store = LegacyAllocationExceptionStores.newMemoryLegacyAllocationExceptionStore();
        LegacyAllocationException item = LegacyAllocationExceptions.newLegacyAllocationException("code-213", "label-37");
        store.save(item);
        LegacyAllocationException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
