package com.acme.finance.investor.distribution.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictDistributionSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictDistributionSummaryStore store = StrictDistributionSummaryStores.newMemoryStrictDistributionSummaryStore();
        StrictDistributionSummary item = StrictDistributionSummaries.newStrictDistributionSummary("code-5", "label-657");
        store.save(item);
        StrictDistributionSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
