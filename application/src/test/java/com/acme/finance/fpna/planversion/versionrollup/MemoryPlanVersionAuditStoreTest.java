package com.acme.finance.fpna.planversion.versionrollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPlanVersionAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        PlanVersionAuditStore store = PlanVersionAuditStores.newMemoryPlanVersionAuditStore();
        PlanVersionAudit item = PlanVersionAudits.newPlanVersionAudit("code-367", "title-382");
        store.save(item);
        PlanVersionAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
