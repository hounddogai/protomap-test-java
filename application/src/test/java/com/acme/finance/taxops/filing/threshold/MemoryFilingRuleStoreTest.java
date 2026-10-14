package com.acme.finance.taxops.filing.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingRuleStore store = FilingRuleStores.newMemoryFilingRuleStore();
        FilingRule item = FilingRules.newFilingRule("code-944", "label-311");
        store.save(item);
        FilingRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
