package com.acme.finance.credit.limitbreach.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLimitBreachAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        LimitBreachAgreementStore store = LimitBreachAgreementStores.newMemoryLimitBreachAgreementStore();
        LimitBreachAgreement item = LimitBreachAgreements.newLimitBreachAgreement("code-629", "name-336");
        store.save(item);
        LimitBreachAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
