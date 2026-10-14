package com.acme.finance.regreport.filing.filingsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingFilingRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingFilingRuleStore store = PendingFilingRuleStores.newMemoryPendingFilingRuleStore();
        PendingFilingRule item = PendingFilingRules.newPendingFilingRule("code-85", "title-197");
        store.save(item);
        PendingFilingRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
