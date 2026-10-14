package com.acme.finance.revrec.billing.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBillingDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        BillingDraftStore store = BillingDraftStores.newMemoryBillingDraftStore();
        BillingDraft item = BillingDrafts.newBillingDraft("code-667", "label-304");
        store.save(item);
        BillingDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
