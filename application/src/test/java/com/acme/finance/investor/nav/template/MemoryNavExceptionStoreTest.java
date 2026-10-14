package com.acme.finance.investor.nav.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryNavExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        NavExceptionStore store = NavExceptionStores.newMemoryNavExceptionStore();
        NavException item = NavExceptions.newNavException("code-6", "name-556");
        store.save(item);
        NavException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
