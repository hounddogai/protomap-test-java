package com.acme.finance.credit.covenant.covenanttarget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryCovenantAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryCovenantAuditStore store = PrimaryCovenantAuditStores.newMemoryPrimaryCovenantAuditStore();
        PrimaryCovenantAudit item = PrimaryCovenantAudits.newPrimaryCovenantAudit("code-998", "label-320");
        store.save(item);
        PrimaryCovenantAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
