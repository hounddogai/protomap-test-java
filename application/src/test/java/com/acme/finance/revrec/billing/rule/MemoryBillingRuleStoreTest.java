package com.acme.finance.revrec.billing.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBillingRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        BillingRuleStore store = BillingRuleStores.newMemoryBillingRuleStore();
        BillingRule item = BillingRules.newBillingRule("code-240", "label-296");
        store.save(item);
        BillingRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
