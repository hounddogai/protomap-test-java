package com.acme.finance.leasing.renewal.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRenewalExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        RenewalExceptionStore store = RenewalExceptionStores.newMemoryRenewalExceptionStore();
        RenewalException item = RenewalExceptions.newRenewalException("code-918", "title-560");
        store.save(item);
        RenewalException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
