package com.acme.finance.cashmgmt.cashposition.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCashPositionRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        CashPositionRuleStore store = CashPositionRuleStores.newMemoryCashPositionRuleStore();
        CashPositionRule item = CashPositionRules.newCashPositionRule("code-717", "name-414");
        store.save(item);
        CashPositionRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
