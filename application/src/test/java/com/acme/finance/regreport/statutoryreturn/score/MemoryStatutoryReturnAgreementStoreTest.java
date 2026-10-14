package com.acme.finance.regreport.statutoryreturn.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStatutoryReturnAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        StatutoryReturnAgreementStore store = StatutoryReturnAgreementStores.newMemoryStatutoryReturnAgreementStore();
        StatutoryReturnAgreement item = StatutoryReturnAgreements.newStatutoryReturnAgreement("code-601", "title-697");
        store.save(item);
        StatutoryReturnAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
