package com.acme.finance.taxops.filing.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingAgreementStore store = FilingAgreementStores.newMemoryFilingAgreementStore();
        FilingAgreement item = FilingAgreements.newFilingAgreement("code-693", "label-217");
        store.save(item);
        FilingAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
