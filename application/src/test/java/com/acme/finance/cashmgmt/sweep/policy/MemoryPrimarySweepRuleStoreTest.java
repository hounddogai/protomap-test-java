package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimarySweepRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimarySweepRuleStore store = PrimarySweepRuleStores.newMemoryPrimarySweepRuleStore();
        PrimarySweepRule item = PrimarySweepRules.newPrimarySweepRule("code-221", "name-901");
        store.save(item);
        PrimarySweepRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
