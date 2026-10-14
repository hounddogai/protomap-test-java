package com.acme.finance.cashmgmt.bankstatement.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBankStatementGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        BankStatementGroupStore store = BankStatementGroupStores.newMemoryBankStatementGroupStore();
        BankStatementGroup item = BankStatementGroups.newBankStatementGroup("code-607", "label-991");
        store.save(item);
        BankStatementGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
