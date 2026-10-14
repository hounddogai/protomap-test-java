package com.acme.finance.investor.nav.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredNavRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredNavRuleStore store = TieredNavRuleStores.newMemoryTieredNavRuleStore();
        TieredNavRule item = TieredNavRules.newTieredNavRule("code-967", "title-894");
        store.save(item);
        TieredNavRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
