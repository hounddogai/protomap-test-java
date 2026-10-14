package com.acme.finance.credit.covenant.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCovenantAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        CovenantAuditStore store = CovenantAuditStores.newMemoryCovenantAuditStore();
        CovenantAudit item = CovenantAudits.newCovenantAudit("code-262", "name-787");
        store.save(item);
        CovenantAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
