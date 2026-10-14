package com.acme.finance.cashmgmt.bankstatement.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingBankStatementEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingBankStatementEntryStore store = PendingBankStatementEntryStores.newMemoryPendingBankStatementEntryStore();
        PendingBankStatementEntry item = PendingBankStatementEntries.newPendingBankStatementEntry("code-933", "name-490");
        store.save(item);
        PendingBankStatementEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
