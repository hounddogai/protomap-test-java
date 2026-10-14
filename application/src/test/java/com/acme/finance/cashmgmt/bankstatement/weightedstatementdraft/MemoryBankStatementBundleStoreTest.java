package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBankStatementBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        BankStatementBundleStore store = BankStatementBundleStores.newMemoryBankStatementBundleStore();
        BankStatementBundle item = BankStatementBundles.newBankStatementBundle("code-937", "label-677");
        store.save(item);
        BankStatementBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
