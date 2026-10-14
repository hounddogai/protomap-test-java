package com.acme.finance.cashmgmt.bankstatement.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingBankStatementEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingBankStatementEstimateStore store = PendingBankStatementEstimateStores.newMemoryPendingBankStatementEstimateStore();
        PendingBankStatementEstimate item = PendingBankStatementEstimates.newPendingBankStatementEstimate("code-302", "name-795");
        store.save(item);
        PendingBankStatementEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
