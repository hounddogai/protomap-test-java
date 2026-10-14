package com.acme.finance.closeops.elimination.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryEliminationRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        EliminationRuleStore store = EliminationRuleStores.newMemoryEliminationRuleStore();
        EliminationRule item = EliminationRules.newEliminationRule("code-552", "name-329");
        store.save(item);
        EliminationRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
