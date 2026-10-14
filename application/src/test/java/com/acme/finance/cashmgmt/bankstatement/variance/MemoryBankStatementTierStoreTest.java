package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBankStatementTierStoreTest {
    @Test
    void findsWhatItSaved() {
        BankStatementTierStore store = BankStatementTierStores.newMemoryBankStatementTierStore();
        BankStatementTier item = BankStatementTiers.newBankStatementTier("code-899", "title-443");
        store.save(item);
        BankStatementTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
