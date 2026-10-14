package com.acme.finance.fpna.variance.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVarianceAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        VarianceAgreementStore store = VarianceAgreementStores.newMemoryVarianceAgreementStore();
        VarianceAgreement item = VarianceAgreements.newVarianceAgreement("code-411", "name-557");
        store.save(item);
        VarianceAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
