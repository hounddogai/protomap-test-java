package com.acme.finance.cashmgmt.bankstatement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBankStatementRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        BankStatementRollupStore store = BankStatementRollupStores.newMemoryBankStatementRollupStore();
        BankStatementRollup item = BankStatementRollups.newBankStatementRollup("code-971", "label-467");
        store.save(item);
        BankStatementRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
