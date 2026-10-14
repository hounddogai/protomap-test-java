package com.acme.finance.revrec.deferral.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalDeferralBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalDeferralBatchStore store = GlobalDeferralBatchStores.newMemoryGlobalDeferralBatchStore();
        GlobalDeferralBatch item = GlobalDeferralBatches.newGlobalDeferralBatch("code-148", "label-427");
        store.save(item);
        GlobalDeferralBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
