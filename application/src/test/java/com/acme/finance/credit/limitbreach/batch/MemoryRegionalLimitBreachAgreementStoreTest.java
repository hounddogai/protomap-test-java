package com.acme.finance.credit.limitbreach.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalLimitBreachAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalLimitBreachAgreementStore store = RegionalLimitBreachAgreementStores.newMemoryRegionalLimitBreachAgreementStore();
        RegionalLimitBreachAgreement item = RegionalLimitBreachAgreements.newRegionalLimitBreachAgreement("code-827", "title-891");
        store.save(item);
        RegionalLimitBreachAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
