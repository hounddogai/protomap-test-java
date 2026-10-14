package com.acme.finance.fpna.driver.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalDriverExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalDriverExceptionStore store = GlobalDriverExceptionStores.newMemoryGlobalDriverExceptionStore();
        GlobalDriverException item = GlobalDriverExceptions.newGlobalDriverException("code-569", "title-157");
        store.save(item);
        GlobalDriverException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
