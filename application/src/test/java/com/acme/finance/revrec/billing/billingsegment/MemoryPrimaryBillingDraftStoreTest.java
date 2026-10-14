package com.acme.finance.revrec.billing.billingsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryBillingDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryBillingDraftStore store = PrimaryBillingDraftStores.newMemoryPrimaryBillingDraftStore();
        PrimaryBillingDraft item = PrimaryBillingDrafts.newPrimaryBillingDraft("code-732", "title-408");
        store.save(item);
        PrimaryBillingDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
