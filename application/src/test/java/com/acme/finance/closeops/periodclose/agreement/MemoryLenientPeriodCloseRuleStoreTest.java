package com.acme.finance.closeops.periodclose.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientPeriodCloseRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientPeriodCloseRuleStore store = LenientPeriodCloseRuleStores.newMemoryLenientPeriodCloseRuleStore();
        LenientPeriodCloseRule item = LenientPeriodCloseRules.newLenientPeriodCloseRule("code-504", "name-906");
        store.save(item);
        LenientPeriodCloseRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
