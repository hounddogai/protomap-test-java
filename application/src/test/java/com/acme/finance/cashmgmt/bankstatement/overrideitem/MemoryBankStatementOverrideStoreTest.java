package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBankStatementOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        BankStatementOverrideStore store = BankStatementOverrideStores.newMemoryBankStatementOverrideStore();
        BankStatementOverride item = BankStatementOverrides.newBankStatementOverride("code-702", "name-716");
        store.save(item);
        BankStatementOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
