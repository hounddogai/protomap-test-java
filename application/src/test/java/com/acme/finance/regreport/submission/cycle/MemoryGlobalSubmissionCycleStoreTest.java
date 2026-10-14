package com.acme.finance.regreport.submission.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalSubmissionCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalSubmissionCycleStore store = GlobalSubmissionCycleStores.newMemoryGlobalSubmissionCycleStore();
        GlobalSubmissionCycle item = GlobalSubmissionCycles.newGlobalSubmissionCycle("code-868", "label-681");
        store.save(item);
        GlobalSubmissionCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
