package com.acme.finance.regreport.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryFilingExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryFilingExceptionStore store = PrimaryFilingExceptionStores.newMemoryPrimaryFilingExceptionStore();
        PrimaryFilingException item = PrimaryFilingExceptions.newPrimaryFilingException("code-604", "label-813");
        store.save(item);
        PrimaryFilingException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
