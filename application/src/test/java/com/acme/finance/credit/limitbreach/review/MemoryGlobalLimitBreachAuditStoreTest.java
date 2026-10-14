package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalLimitBreachAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalLimitBreachAuditStore store = GlobalLimitBreachAuditStores.newMemoryGlobalLimitBreachAuditStore();
        GlobalLimitBreachAudit item = GlobalLimitBreachAudits.newGlobalLimitBreachAudit("code-278", "name-725");
        store.save(item);
        GlobalLimitBreachAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
