package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRightOfUseExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        RightOfUseExceptionStore store = RightOfUseExceptionStores.newMemoryRightOfUseExceptionStore();
        RightOfUseException item = RightOfUseExceptions.newRightOfUseException("code-307", "name-632");
        store.save(item);
        RightOfUseException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
