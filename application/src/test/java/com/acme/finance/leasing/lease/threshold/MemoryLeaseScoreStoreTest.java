package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLeaseScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        LeaseScoreStore store = LeaseScoreStores.newMemoryLeaseScoreStore();
        LeaseScore item = LeaseScores.newLeaseScore("code-619", "name-590");
        store.save(item);
        LeaseScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
