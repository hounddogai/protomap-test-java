package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalRenewalDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalRenewalDraftStore store = RegionalRenewalDraftStores.newMemoryRegionalRenewalDraftStore();
        RegionalRenewalDraft item = RegionalRenewalDrafts.newRegionalRenewalDraft("code-442", "label-664");
        store.save(item);
        RegionalRenewalDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
