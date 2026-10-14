package com.acme.finance.credit.covenant.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledCovenantAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledCovenantAuditStore store = ScheduledCovenantAuditStores.newMemoryScheduledCovenantAuditStore();
        ScheduledCovenantAudit item = ScheduledCovenantAudits.newScheduledCovenantAudit("code-766", "label-659");
        store.save(item);
        ScheduledCovenantAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
