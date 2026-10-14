package com.acme.finance.credit.creditline.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCreditLineExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        CreditLineExceptionStore store = CreditLineExceptionStores.newMemoryCreditLineExceptionStore();
        CreditLineException item = CreditLineExceptions.newCreditLineException("code-3", "title-607");
        store.save(item);
        CreditLineException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
