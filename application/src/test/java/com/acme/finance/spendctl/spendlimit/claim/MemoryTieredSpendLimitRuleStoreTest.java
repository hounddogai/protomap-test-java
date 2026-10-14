package com.acme.finance.spendctl.spendlimit.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredSpendLimitRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredSpendLimitRuleStore store = TieredSpendLimitRuleStores.newMemoryTieredSpendLimitRuleStore();
        TieredSpendLimitRule item = TieredSpendLimitRules.newTieredSpendLimitRule("code-11", "name-654");
        store.save(item);
        TieredSpendLimitRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
