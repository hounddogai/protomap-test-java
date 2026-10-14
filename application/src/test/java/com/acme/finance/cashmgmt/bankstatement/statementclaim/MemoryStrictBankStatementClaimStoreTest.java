package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictBankStatementClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictBankStatementClaimStore store = StrictBankStatementClaimStores.newMemoryStrictBankStatementClaimStore();
        StrictBankStatementClaim item = StrictBankStatementClaims.newStrictBankStatementClaim("code-859", "name-148");
        store.save(item);
        StrictBankStatementClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
