package com.acme.finance.closeops.reconciliation.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReconciliationAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        ReconciliationAgreementStore store = ReconciliationAgreementStores.newMemoryReconciliationAgreementStore();
        ReconciliationAgreement item = ReconciliationAgreements.newReconciliationAgreement("code-655", "name-326");
        store.save(item);
        ReconciliationAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
