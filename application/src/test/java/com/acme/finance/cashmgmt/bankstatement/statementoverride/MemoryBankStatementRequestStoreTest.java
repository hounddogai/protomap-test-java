package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBankStatementRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        BankStatementRequestStore store = BankStatementRequestStores.newMemoryBankStatementRequestStore();
        BankStatementRequest item = BankStatementRequests.newBankStatementRequest("code-435", "label-217");
        store.save(item);
        BankStatementRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
