package com.acme.finance.taxops.taxreturn.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingTaxReturnRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingTaxReturnRecordStore store = PendingTaxReturnRecordStores.newMemoryPendingTaxReturnRecordStore();
        PendingTaxReturnRecord item = PendingTaxReturnRecords.newPendingTaxReturnRecord("code-895", "title-675");
        store.save(item);
        PendingTaxReturnRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
