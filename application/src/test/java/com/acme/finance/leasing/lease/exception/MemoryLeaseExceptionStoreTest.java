package com.acme.finance.leasing.lease.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLeaseExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        LeaseExceptionStore store = LeaseExceptionStores.newMemoryLeaseExceptionStore();
        LeaseException item = LeaseExceptions.newLeaseException("code-324", "title-114");
        store.save(item);
        LeaseException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
