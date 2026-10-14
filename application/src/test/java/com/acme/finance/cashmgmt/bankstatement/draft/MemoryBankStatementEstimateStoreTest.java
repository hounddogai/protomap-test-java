package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBankStatementEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        BankStatementEstimateStore store = BankStatementEstimateStores.newMemoryBankStatementEstimateStore();
        BankStatementEstimate item = BankStatementEstimates.newBankStatementEstimate("code-56", "label-930");
        store.save(item);
        BankStatementEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
