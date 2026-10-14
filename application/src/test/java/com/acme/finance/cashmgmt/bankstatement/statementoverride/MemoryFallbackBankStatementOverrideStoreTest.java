package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackBankStatementOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackBankStatementOverrideStore store = FallbackBankStatementOverrideStores.newMemoryFallbackBankStatementOverrideStore();
        FallbackBankStatementOverride item = FallbackBankStatementOverrides.newFallbackBankStatementOverride("code-12", "name-785");
        store.save(item);
        FallbackBankStatementOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
