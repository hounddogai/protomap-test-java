package com.acme.finance.taxops.provision.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryProvisionAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        ProvisionAgreementStore store = ProvisionAgreementStores.newMemoryProvisionAgreementStore();
        ProvisionAgreement item = ProvisionAgreements.newProvisionAgreement("code-511", "name-777");
        store.save(item);
        ProvisionAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
