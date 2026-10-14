package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRightOfUseSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        RightOfUseSummaryStore store = RightOfUseSummaryStores.newMemoryRightOfUseSummaryStore();
        RightOfUseSummary item = RightOfUseSummaries.newRightOfUseSummary("code-32", "name-222");
        store.save(item);
        RightOfUseSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
