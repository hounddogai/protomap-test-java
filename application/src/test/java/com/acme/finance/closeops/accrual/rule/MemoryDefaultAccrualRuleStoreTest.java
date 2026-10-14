package com.acme.finance.closeops.accrual.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultAccrualRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultAccrualRuleStore store = DefaultAccrualRuleStores.newMemoryDefaultAccrualRuleStore();
        DefaultAccrualRule item = DefaultAccrualRules.newDefaultAccrualRule("code-273", "label-262");
        store.save(item);
        DefaultAccrualRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
