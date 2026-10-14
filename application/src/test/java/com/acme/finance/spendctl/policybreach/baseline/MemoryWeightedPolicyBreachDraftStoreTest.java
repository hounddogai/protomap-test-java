package com.acme.finance.spendctl.policybreach.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedPolicyBreachDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedPolicyBreachDraftStore store = WeightedPolicyBreachDraftStores.newMemoryWeightedPolicyBreachDraftStore();
        WeightedPolicyBreachDraft item = WeightedPolicyBreachDrafts.newWeightedPolicyBreachDraft("code-179", "name-987");
        store.save(item);
        WeightedPolicyBreachDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
