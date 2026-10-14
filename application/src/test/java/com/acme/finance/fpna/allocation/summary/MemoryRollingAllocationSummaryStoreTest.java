package com.acme.finance.fpna.allocation.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingAllocationSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingAllocationSummaryStore store = RollingAllocationSummaryStores.newMemoryRollingAllocationSummaryStore();
        RollingAllocationSummary item = RollingAllocationSummaries.newRollingAllocationSummary("code-548", "label-310");
        store.save(item);
        RollingAllocationSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
