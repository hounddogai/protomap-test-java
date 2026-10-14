package com.acme.finance.taxops.filing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledFilingRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledFilingRuleStore store = ScheduledFilingRuleStores.newMemoryScheduledFilingRuleStore();
        ScheduledFilingRule item = ScheduledFilingRules.newScheduledFilingRule("code-130", "title-493");
        store.save(item);
        ScheduledFilingRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
