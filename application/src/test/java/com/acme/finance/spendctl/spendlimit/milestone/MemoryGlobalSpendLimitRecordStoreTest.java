package com.acme.finance.spendctl.spendlimit.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalSpendLimitRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalSpendLimitRecordStore store = GlobalSpendLimitRecordStores.newMemoryGlobalSpendLimitRecordStore();
        GlobalSpendLimitRecord item = GlobalSpendLimitRecords.newGlobalSpendLimitRecord("code-906", "label-586");
        store.save(item);
        GlobalSpendLimitRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
