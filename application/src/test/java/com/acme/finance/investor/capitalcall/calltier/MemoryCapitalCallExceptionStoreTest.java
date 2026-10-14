package com.acme.finance.investor.capitalcall.calltier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCapitalCallExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        CapitalCallExceptionStore store = CapitalCallExceptionStores.newMemoryCapitalCallExceptionStore();
        CapitalCallException item = CapitalCallExceptions.newCapitalCallException("code-911", "name-398");
        store.save(item);
        CapitalCallException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
