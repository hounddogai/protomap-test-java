package com.acme.finance.credit.creditline.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCreditLineRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        CreditLineRequestStore store = CreditLineRequestStores.newMemoryCreditLineRequestStore();
        CreditLineRequest item = CreditLineRequests.newCreditLineRequest("code-457", "title-668");
        store.save(item);
        CreditLineRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
