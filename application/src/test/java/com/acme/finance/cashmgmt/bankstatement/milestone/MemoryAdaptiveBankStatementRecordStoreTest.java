package com.acme.finance.cashmgmt.bankstatement.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveBankStatementRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveBankStatementRecordStore store = AdaptiveBankStatementRecordStores.newMemoryAdaptiveBankStatementRecordStore();
        AdaptiveBankStatementRecord item = AdaptiveBankStatementRecords.newAdaptiveBankStatementRecord("code-824", "name-846");
        store.save(item);
        AdaptiveBankStatementRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
