package com.acme.finance.cashmgmt.sweep.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySweepRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        SweepRuleStore store = SweepRuleStores.newMemorySweepRuleStore();
        SweepRule item = SweepRules.newSweepRule("code-220", "name-128");
        store.save(item);
        SweepRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
