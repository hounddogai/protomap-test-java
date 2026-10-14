package com.acme.finance.closeops.reconciliation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyReconciliationAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyReconciliationAuditStore store = LegacyReconciliationAuditStores.newMemoryLegacyReconciliationAuditStore();
        LegacyReconciliationAudit item = LegacyReconciliationAudits.newLegacyReconciliationAudit("code-188", "title-822");
        store.save(item);
        LegacyReconciliationAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
