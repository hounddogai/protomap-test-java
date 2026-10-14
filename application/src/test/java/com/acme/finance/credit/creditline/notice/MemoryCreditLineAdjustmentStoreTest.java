package com.acme.finance.credit.creditline.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCreditLineAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        CreditLineAdjustmentStore store = CreditLineAdjustmentStores.newMemoryCreditLineAdjustmentStore();
        CreditLineAdjustment item = CreditLineAdjustments.newCreditLineAdjustment("code-324", "title-712");
        store.save(item);
        CreditLineAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
