package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedLimitBreachTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedLimitBreachTemplateStore store = CappedLimitBreachTemplateStores.newMemoryCappedLimitBreachTemplateStore();
        CappedLimitBreachTemplate item = CappedLimitBreachTemplates.newCappedLimitBreachTemplate("code-344", "label-904");
        store.save(item);
        CappedLimitBreachTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
