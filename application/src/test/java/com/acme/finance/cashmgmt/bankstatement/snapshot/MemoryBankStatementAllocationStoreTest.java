package com.acme.finance.cashmgmt.bankstatement.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBankStatementAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        BankStatementAllocationStore store = BankStatementAllocationStores.newMemoryBankStatementAllocationStore();
        BankStatementAllocation item = BankStatementAllocations.newBankStatementAllocation("code-595", "name-930");
        store.save(item);
        BankStatementAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
