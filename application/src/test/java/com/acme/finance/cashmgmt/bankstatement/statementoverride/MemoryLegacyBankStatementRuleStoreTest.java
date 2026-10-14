package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyBankStatementRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyBankStatementRuleStore store = LegacyBankStatementRuleStores.newMemoryLegacyBankStatementRuleStore();
        LegacyBankStatementRule item = LegacyBankStatementRules.newLegacyBankStatementRule("code-379", "label-436");
        store.save(item);
        LegacyBankStatementRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
