package com.acme.finance.revrec.deferral.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingDeferralDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingDeferralDraftStore store = PendingDeferralDraftStores.newMemoryPendingDeferralDraftStore();
        PendingDeferralDraft item = PendingDeferralDrafts.newPendingDeferralDraft("code-431", "label-378");
        store.save(item);
        PendingDeferralDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
