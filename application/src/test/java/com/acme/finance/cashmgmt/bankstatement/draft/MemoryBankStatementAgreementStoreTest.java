package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBankStatementAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        BankStatementAgreementStore store = BankStatementAgreementStores.newMemoryBankStatementAgreementStore();
        BankStatementAgreement item = BankStatementAgreements.newBankStatementAgreement("code-105", "name-151");
        store.save(item);
        BankStatementAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
