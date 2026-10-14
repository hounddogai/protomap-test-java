package com.acme.finance.revrec.standaloneprice.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStandalonePriceRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        StandalonePriceRuleStore store = StandalonePriceRuleStores.newMemoryStandalonePriceRuleStore();
        StandalonePriceRule item = StandalonePriceRules.newStandalonePriceRule("code-665", "title-798");
        store.save(item);
        StandalonePriceRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
