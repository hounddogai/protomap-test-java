package com.acme.finance.fpna.headcountplan.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingHeadcountPlanTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingHeadcountPlanTemplateStore store = RollingHeadcountPlanTemplateStores.newMemoryRollingHeadcountPlanTemplateStore();
        RollingHeadcountPlanTemplate item = RollingHeadcountPlanTemplates.newRollingHeadcountPlanTemplate("code-176", "title-532");
        store.save(item);
        RollingHeadcountPlanTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
