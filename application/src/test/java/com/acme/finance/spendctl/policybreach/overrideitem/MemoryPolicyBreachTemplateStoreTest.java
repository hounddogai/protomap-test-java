package com.acme.finance.spendctl.policybreach.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPolicyBreachTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        PolicyBreachTemplateStore store = PolicyBreachTemplateStores.newMemoryPolicyBreachTemplateStore();
        PolicyBreachTemplate item = PolicyBreachTemplates.newPolicyBreachTemplate("code-44", "label-964");
        store.save(item);
        PolicyBreachTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
