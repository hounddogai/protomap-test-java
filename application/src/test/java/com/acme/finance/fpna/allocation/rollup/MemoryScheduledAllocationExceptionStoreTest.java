package com.acme.finance.fpna.allocation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledAllocationExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledAllocationExceptionStore store = ScheduledAllocationExceptionStores.newMemoryScheduledAllocationExceptionStore();
        ScheduledAllocationException item = ScheduledAllocationExceptions.newScheduledAllocationException("code-307", "title-752");
        store.save(item);
        ScheduledAllocationException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
