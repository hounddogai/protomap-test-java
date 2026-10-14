package com.acme.finance.closeops.periodclose.closerule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedPeriodCloseRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedPeriodCloseRuleStore store = CappedPeriodCloseRuleStores.newMemoryCappedPeriodCloseRuleStore();
        CappedPeriodCloseRule item = CappedPeriodCloseRules.newCappedPeriodCloseRule("code-658", "label-725");
        store.save(item);
        CappedPeriodCloseRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
