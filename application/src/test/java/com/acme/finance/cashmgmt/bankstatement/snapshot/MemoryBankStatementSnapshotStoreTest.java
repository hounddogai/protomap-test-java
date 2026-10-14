package com.acme.finance.cashmgmt.bankstatement.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBankStatementSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        BankStatementSnapshotStore store = BankStatementSnapshotStores.newMemoryBankStatementSnapshotStore();
        BankStatementSnapshot item = BankStatementSnapshots.newBankStatementSnapshot("code-253", "title-759");
        store.save(item);
        BankStatementSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
