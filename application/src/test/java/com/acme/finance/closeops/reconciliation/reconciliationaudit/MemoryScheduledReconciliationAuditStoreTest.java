package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledReconciliationAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledReconciliationAuditStore store = ScheduledReconciliationAuditStores.newMemoryScheduledReconciliationAuditStore();
        ScheduledReconciliationAudit item = ScheduledReconciliationAudits.newScheduledReconciliationAudit("code-671", "name-149");
        store.save(item);
        ScheduledReconciliationAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
