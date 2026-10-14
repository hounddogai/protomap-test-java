package com.acme.finance.leasing.amortization.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAmortizationDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        AmortizationDraftStore store = AmortizationDraftStores.newMemoryAmortizationDraftStore();
        AmortizationDraft item = AmortizationDrafts.newAmortizationDraft("code-159", "title-544");
        store.save(item);
        AmortizationDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
