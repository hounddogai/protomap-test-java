package com.acme.finance.cashmgmt.bankstatement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBankStatementClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        BankStatementClaimStore store = BankStatementClaimStores.newMemoryBankStatementClaimStore();
        BankStatementClaim item = BankStatementClaims.newBankStatementClaim("code-380", "name-542");
        store.save(item);
        BankStatementClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
