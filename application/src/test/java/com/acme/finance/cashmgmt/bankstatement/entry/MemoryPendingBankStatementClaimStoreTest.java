package com.acme.finance.cashmgmt.bankstatement.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingBankStatementClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingBankStatementClaimStore store = PendingBankStatementClaimStores.newMemoryPendingBankStatementClaimStore();
        PendingBankStatementClaim item = PendingBankStatementClaims.newPendingBankStatementClaim("code-47", "label-500");
        store.save(item);
        PendingBankStatementClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
