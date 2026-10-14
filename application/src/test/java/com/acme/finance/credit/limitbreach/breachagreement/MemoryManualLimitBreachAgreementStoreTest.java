package com.acme.finance.credit.limitbreach.breachagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualLimitBreachAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualLimitBreachAgreementStore store = ManualLimitBreachAgreementStores.newMemoryManualLimitBreachAgreementStore();
        ManualLimitBreachAgreement item = ManualLimitBreachAgreements.newManualLimitBreachAgreement("code-833", "label-582");
        store.save(item);
        ManualLimitBreachAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
