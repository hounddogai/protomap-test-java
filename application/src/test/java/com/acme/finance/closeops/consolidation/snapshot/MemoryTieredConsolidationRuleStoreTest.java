package com.acme.finance.closeops.consolidation.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredConsolidationRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredConsolidationRuleStore store = TieredConsolidationRuleStores.newMemoryTieredConsolidationRuleStore();
        TieredConsolidationRule item = TieredConsolidationRules.newTieredConsolidationRule("code-75", "label-223");
        store.save(item);
        TieredConsolidationRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
