package com.acme.finance.credit.covenant.covenantclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCovenantExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        CovenantExceptionStore store = CovenantExceptionStores.newMemoryCovenantExceptionStore();
        CovenantException item = CovenantExceptions.newCovenantException("code-348", "title-474");
        store.save(item);
        CovenantException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
