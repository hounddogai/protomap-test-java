package com.acme.finance.closeops.consolidation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryConsolidationAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryConsolidationAgreementStore store = PrimaryConsolidationAgreementStores.newMemoryPrimaryConsolidationAgreementStore();
        PrimaryConsolidationAgreement item = PrimaryConsolidationAgreements.newPrimaryConsolidationAgreement("code-811", "title-164");
        store.save(item);
        PrimaryConsolidationAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
