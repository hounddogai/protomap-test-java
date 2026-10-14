package com.acme.finance.credit.limitbreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLimitBreachDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        LimitBreachDraftStore store = LimitBreachDraftStores.newMemoryLimitBreachDraftStore();
        LimitBreachDraft item = LimitBreachDrafts.newLimitBreachDraft("code-574", "title-584");
        store.save(item);
        LimitBreachDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
