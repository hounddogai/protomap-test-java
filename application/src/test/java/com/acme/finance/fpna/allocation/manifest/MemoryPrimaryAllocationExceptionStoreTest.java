package com.acme.finance.fpna.allocation.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryAllocationExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryAllocationExceptionStore store = PrimaryAllocationExceptionStores.newMemoryPrimaryAllocationExceptionStore();
        PrimaryAllocationException item = PrimaryAllocationExceptions.newPrimaryAllocationException("code-199", "name-13");
        store.save(item);
        PrimaryAllocationException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
