package com.acme.finance.closeops.journal.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingJournalAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingJournalAgreementStore store = RollingJournalAgreementStores.newMemoryRollingJournalAgreementStore();
        RollingJournalAgreement item = RollingJournalAgreements.newRollingJournalAgreement("code-800", "label-306");
        store.save(item);
        RollingJournalAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
