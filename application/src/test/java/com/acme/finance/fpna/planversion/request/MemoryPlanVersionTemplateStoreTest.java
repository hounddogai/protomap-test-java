package com.acme.finance.fpna.planversion.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPlanVersionTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        PlanVersionTemplateStore store = PlanVersionTemplateStores.newMemoryPlanVersionTemplateStore();
        PlanVersionTemplate item = PlanVersionTemplates.newPlanVersionTemplate("code-838", "title-134");
        store.save(item);
        PlanVersionTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
