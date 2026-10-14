package com.acme.finance.cashmgmt.bankstatement.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBankStatementWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        BankStatementWindowStore store = BankStatementWindowStores.newMemoryBankStatementWindowStore();
        BankStatementWindow item = BankStatementWindows.newBankStatementWindow("code-767", "name-232");
        store.save(item);
        BankStatementWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
