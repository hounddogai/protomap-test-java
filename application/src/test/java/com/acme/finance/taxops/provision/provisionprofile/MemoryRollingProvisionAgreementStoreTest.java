package com.acme.finance.taxops.provision.provisionprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingProvisionAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingProvisionAgreementStore store = RollingProvisionAgreementStores.newMemoryRollingProvisionAgreementStore();
        RollingProvisionAgreement item = RollingProvisionAgreements.newRollingProvisionAgreement("code-883", "name-690");
        store.save(item);
        RollingProvisionAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
