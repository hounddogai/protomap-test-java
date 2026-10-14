package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBankStatementRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        BankStatementRuleStore store = BankStatementRuleStores.newMemoryBankStatementRuleStore();
        BankStatementRule item = BankStatementRules.newBankStatementRule("code-241", "label-237");
        store.save(item);
        BankStatementRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
