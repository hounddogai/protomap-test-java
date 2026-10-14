package com.acme.finance.leasing.renewal.renewalschedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRenewalDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        RenewalDraftStore store = RenewalDraftStores.newMemoryRenewalDraftStore();
        RenewalDraft item = RenewalDrafts.newRenewalDraft("code-672", "name-306");
        store.save(item);
        RenewalDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
