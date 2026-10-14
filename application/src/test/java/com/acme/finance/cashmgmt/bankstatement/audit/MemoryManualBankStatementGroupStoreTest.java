package com.acme.finance.cashmgmt.bankstatement.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualBankStatementGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualBankStatementGroupStore store = ManualBankStatementGroupStores.newMemoryManualBankStatementGroupStore();
        ManualBankStatementGroup item = ManualBankStatementGroups.newManualBankStatementGroup("code-811", "name-165");
        store.save(item);
        ManualBankStatementGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
