package com.acme.finance.regreport.template.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTemplatePlanStoreTest {
    @Test
    void findsWhatItSaved() {
        TemplatePlanStore store = TemplatePlanStores.newMemoryTemplatePlanStore();
        TemplatePlan item = TemplatePlans.newTemplatePlan("code-897", "title-650");
        store.save(item);
        TemplatePlan found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
