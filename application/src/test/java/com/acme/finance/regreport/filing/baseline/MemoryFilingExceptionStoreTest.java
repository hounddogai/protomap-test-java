package com.acme.finance.regreport.filing.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingExceptionStore store = FilingExceptionStores.newMemoryFilingExceptionStore();
        FilingException item = FilingExceptions.newFilingException("code-481", "label-384");
        store.save(item);
        FilingException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
