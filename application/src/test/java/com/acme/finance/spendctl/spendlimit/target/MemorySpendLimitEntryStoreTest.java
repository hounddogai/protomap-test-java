package com.acme.finance.spendctl.spendlimit.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySpendLimitEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        SpendLimitEntryStore store = SpendLimitEntryStores.newMemorySpendLimitEntryStore();
        SpendLimitEntry item = SpendLimitEntries.newSpendLimitEntry("code-101", "label-53");
        store.save(item);
        SpendLimitEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
