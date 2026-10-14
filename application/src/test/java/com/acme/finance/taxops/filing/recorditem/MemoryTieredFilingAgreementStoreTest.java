package com.acme.finance.taxops.filing.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredFilingAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredFilingAgreementStore store = TieredFilingAgreementStores.newMemoryTieredFilingAgreementStore();
        TieredFilingAgreement item = TieredFilingAgreements.newTieredFilingAgreement("code-799", "name-14");
        store.save(item);
        TieredFilingAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
