package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryConsolidationRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        ConsolidationRuleStore store = ConsolidationRuleStores.newMemoryConsolidationRuleStore();
        ConsolidationRule item = ConsolidationRules.newConsolidationRule("code-404", "label-743");
        store.save(item);
        ConsolidationRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
