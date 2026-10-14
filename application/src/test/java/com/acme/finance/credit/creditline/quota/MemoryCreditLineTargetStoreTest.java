package com.acme.finance.credit.creditline.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCreditLineTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        CreditLineTargetStore store = CreditLineTargetStores.newMemoryCreditLineTargetStore();
        CreditLineTarget item = CreditLineTargets.newCreditLineTarget("code-416", "title-82");
        store.save(item);
        CreditLineTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
