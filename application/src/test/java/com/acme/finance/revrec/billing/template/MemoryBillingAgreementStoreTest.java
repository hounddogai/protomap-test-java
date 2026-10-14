package com.acme.finance.revrec.billing.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBillingAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        BillingAgreementStore store = BillingAgreementStores.newMemoryBillingAgreementStore();
        BillingAgreement item = BillingAgreements.newBillingAgreement("code-48", "name-363");
        store.save(item);
        BillingAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
