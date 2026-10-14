package com.acme.finance.taxops.withholding.withholdingbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWithholdingExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        WithholdingExceptionStore store = WithholdingExceptionStores.newMemoryWithholdingExceptionStore();
        WithholdingException item = WithholdingExceptions.newWithholdingException("code-849", "label-577");
        store.save(item);
        WithholdingException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
