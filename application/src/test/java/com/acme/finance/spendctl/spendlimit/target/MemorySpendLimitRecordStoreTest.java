package com.acme.finance.spendctl.spendlimit.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySpendLimitRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        SpendLimitRecordStore store = SpendLimitRecordStores.newMemorySpendLimitRecordStore();
        SpendLimitRecord item = SpendLimitRecords.newSpendLimitRecord("code-966", "title-973");
        store.save(item);
        SpendLimitRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
