package com.acme.finance.closeops.accrual.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAccrualRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        AccrualRuleStore store = AccrualRuleStores.newMemoryAccrualRuleStore();
        AccrualRule item = AccrualRules.newAccrualRule("code-53", "name-479");
        store.save(item);
        AccrualRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
