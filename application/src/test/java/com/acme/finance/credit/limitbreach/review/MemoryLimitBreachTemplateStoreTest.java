package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLimitBreachTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        LimitBreachTemplateStore store = LimitBreachTemplateStores.newMemoryLimitBreachTemplateStore();
        LimitBreachTemplate item = LimitBreachTemplates.newLimitBreachTemplate("code-704", "label-567");
        store.save(item);
        LimitBreachTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
