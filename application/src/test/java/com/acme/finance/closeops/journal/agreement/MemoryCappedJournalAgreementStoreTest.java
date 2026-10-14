package com.acme.finance.closeops.journal.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedJournalAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedJournalAgreementStore store = CappedJournalAgreementStores.newMemoryCappedJournalAgreementStore();
        CappedJournalAgreement item = CappedJournalAgreements.newCappedJournalAgreement("code-216", "label-784");
        store.save(item);
        CappedJournalAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
