package com.acme.finance.credit.covenant.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCovenantRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        CovenantRuleStore store = CovenantRuleStores.newMemoryCovenantRuleStore();
        CovenantRule item = CovenantRules.newCovenantRule("code-781", "title-242");
        store.save(item);
        CovenantRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
