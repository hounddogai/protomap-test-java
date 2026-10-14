package com.acme.finance.closeops.periodclose.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPeriodCloseRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        PeriodCloseRuleStore store = PeriodCloseRuleStores.newMemoryPeriodCloseRuleStore();
        PeriodCloseRule item = PeriodCloseRules.newPeriodCloseRule("code-244", "name-509");
        store.save(item);
        PeriodCloseRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
