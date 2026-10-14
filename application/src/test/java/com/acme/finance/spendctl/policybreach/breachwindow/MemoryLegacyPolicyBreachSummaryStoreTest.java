package com.acme.finance.spendctl.policybreach.breachwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyPolicyBreachSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyPolicyBreachSummaryStore store = LegacyPolicyBreachSummaryStores.newMemoryLegacyPolicyBreachSummaryStore();
        LegacyPolicyBreachSummary item = LegacyPolicyBreachSummaries.newLegacyPolicyBreachSummary("code-995", "label-279");
        store.save(item);
        LegacyPolicyBreachSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
