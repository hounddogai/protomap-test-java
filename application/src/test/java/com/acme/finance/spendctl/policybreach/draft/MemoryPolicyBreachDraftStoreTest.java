package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPolicyBreachDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        PolicyBreachDraftStore store = PolicyBreachDraftStores.newMemoryPolicyBreachDraftStore();
        PolicyBreachDraft item = PolicyBreachDrafts.newPolicyBreachDraft("code-7", "name-233");
        store.save(item);
        PolicyBreachDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
