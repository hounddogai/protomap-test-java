package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryDeferralSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryDeferralSummaryStore store = PrimaryDeferralSummaryStores.newMemoryPrimaryDeferralSummaryStore();
        PrimaryDeferralSummary item = PrimaryDeferralSummaries.newPrimaryDeferralSummary("code-433", "label-252");
        store.save(item);
        PrimaryDeferralSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
