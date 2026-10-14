package com.acme.finance.spendctl.policybreach.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPolicyBreachAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        PolicyBreachAuditStore store = PolicyBreachAuditStores.newMemoryPolicyBreachAuditStore();
        PolicyBreachAudit item = PolicyBreachAudits.newPolicyBreachAudit("code-451", "title-844");
        store.save(item);
        PolicyBreachAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
