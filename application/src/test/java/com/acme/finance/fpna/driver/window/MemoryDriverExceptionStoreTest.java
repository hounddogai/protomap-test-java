package com.acme.finance.fpna.driver.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDriverExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        DriverExceptionStore store = DriverExceptionStores.newMemoryDriverExceptionStore();
        DriverException item = DriverExceptions.newDriverException("code-421", "name-526");
        store.save(item);
        DriverException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
