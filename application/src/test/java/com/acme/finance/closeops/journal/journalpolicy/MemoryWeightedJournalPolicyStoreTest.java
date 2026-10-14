package com.acme.finance.closeops.journal.journalpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedJournalPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedJournalPolicyStore store = WeightedJournalPolicyStores.newMemoryWeightedJournalPolicyStore();
        WeightedJournalPolicy item = WeightedJournalPolicies.newWeightedJournalPolicy("code-219", "title-703");
        store.save(item);
        WeightedJournalPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
