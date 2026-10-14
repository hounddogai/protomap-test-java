package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedBankStatementDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedBankStatementDigestStore store = CappedBankStatementDigestStores.newMemoryCappedBankStatementDigestStore();
        CappedBankStatementDigest item = CappedBankStatementDigests.newCappedBankStatementDigest("code-38", "name-90");
        store.save(item);
        CappedBankStatementDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
