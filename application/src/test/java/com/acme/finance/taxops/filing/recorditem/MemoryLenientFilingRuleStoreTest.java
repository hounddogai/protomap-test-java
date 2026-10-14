package com.acme.finance.taxops.filing.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientFilingRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientFilingRuleStore store = LenientFilingRuleStores.newMemoryLenientFilingRuleStore();
        LenientFilingRule item = LenientFilingRules.newLenientFilingRule("code-219", "title-190");
        store.save(item);
        LenientFilingRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
