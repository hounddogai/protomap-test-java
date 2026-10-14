package com.acme.finance.cashmgmt.bankstatement.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBankStatementBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        BankStatementBatchStore store = BankStatementBatchStores.newMemoryBankStatementBatchStore();
        BankStatementBatch item = BankStatementBatches.newBankStatementBatch("code-652", "label-554");
        store.save(item);
        BankStatementBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
