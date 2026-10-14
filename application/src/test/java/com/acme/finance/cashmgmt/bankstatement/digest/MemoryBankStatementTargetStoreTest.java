package com.acme.finance.cashmgmt.bankstatement.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBankStatementTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        BankStatementTargetStore store = BankStatementTargetStores.newMemoryBankStatementTargetStore();
        BankStatementTarget item = BankStatementTargets.newBankStatementTarget("code-286", "name-318");
        store.save(item);
        BankStatementTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
