package com.acme.finance.credit.creditline.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCreditLineRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        CreditLineRecordStore store = CreditLineRecordStores.newMemoryCreditLineRecordStore();
        CreditLineRecord item = CreditLineRecords.newCreditLineRecord("code-990", "name-779");
        store.save(item);
        CreditLineRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
