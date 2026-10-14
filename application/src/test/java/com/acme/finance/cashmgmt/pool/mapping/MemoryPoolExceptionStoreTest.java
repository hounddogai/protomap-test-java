package com.acme.finance.cashmgmt.pool.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPoolExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        PoolExceptionStore store = PoolExceptionStores.newMemoryPoolExceptionStore();
        PoolException item = PoolExceptions.newPoolException("code-508", "name-516");
        store.save(item);
        PoolException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
