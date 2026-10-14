package com.acme.finance.regreport.statutoryreturn.returndraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingStatutoryReturnSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingStatutoryReturnSummaryStore store = RollingStatutoryReturnSummaryStores.newMemoryRollingStatutoryReturnSummaryStore();
        RollingStatutoryReturnSummary item = RollingStatutoryReturnSummaries.newRollingStatutoryReturnSummary("code-671", "name-274");
        store.save(item);
        RollingStatutoryReturnSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
