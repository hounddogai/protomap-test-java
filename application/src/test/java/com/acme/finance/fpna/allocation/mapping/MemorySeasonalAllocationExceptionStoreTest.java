package com.acme.finance.fpna.allocation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalAllocationExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalAllocationExceptionStore store = SeasonalAllocationExceptionStores.newMemorySeasonalAllocationExceptionStore();
        SeasonalAllocationException item = SeasonalAllocationExceptions.newSeasonalAllocationException("code-875", "name-312");
        store.save(item);
        SeasonalAllocationException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
