package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBankStatementVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        BankStatementVarianceStore store = BankStatementVarianceStores.newMemoryBankStatementVarianceStore();
        BankStatementVariance item = BankStatementVariances.newBankStatementVariance("code-292", "label-82");
        store.save(item);
        BankStatementVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
