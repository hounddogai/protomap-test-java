package com.acme.finance.revrec.deferral.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDeferralAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        DeferralAgreementStore store = DeferralAgreementStores.newMemoryDeferralAgreementStore();
        DeferralAgreement item = DeferralAgreements.newDeferralAgreement("code-439", "name-491");
        store.save(item);
        DeferralAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
