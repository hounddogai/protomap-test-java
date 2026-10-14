package com.acme.finance.taxops.taxreturn.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultTaxReturnAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultTaxReturnAgreementStore store = DefaultTaxReturnAgreementStores.newMemoryDefaultTaxReturnAgreementStore();
        DefaultTaxReturnAgreement item = DefaultTaxReturnAgreements.newDefaultTaxReturnAgreement("code-456", "name-946");
        store.save(item);
        DefaultTaxReturnAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
