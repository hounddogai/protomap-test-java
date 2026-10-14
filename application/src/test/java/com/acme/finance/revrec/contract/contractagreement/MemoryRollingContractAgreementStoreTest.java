package com.acme.finance.revrec.contract.contractagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingContractAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingContractAgreementStore store = RollingContractAgreementStores.newMemoryRollingContractAgreementStore();
        RollingContractAgreement item = RollingContractAgreements.newRollingContractAgreement("code-879", "label-684");
        store.save(item);
        RollingContractAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
