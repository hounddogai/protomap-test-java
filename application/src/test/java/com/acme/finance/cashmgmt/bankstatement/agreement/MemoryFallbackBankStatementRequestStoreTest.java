package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackBankStatementRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackBankStatementRequestStore store = FallbackBankStatementRequestStores.newMemoryFallbackBankStatementRequestStore();
        FallbackBankStatementRequest item = FallbackBankStatementRequests.newFallbackBankStatementRequest("code-129", "name-812");
        store.save(item);
        FallbackBankStatementRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
