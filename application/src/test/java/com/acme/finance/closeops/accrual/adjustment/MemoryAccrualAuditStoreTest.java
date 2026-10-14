package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAccrualAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        AccrualAuditStore store = AccrualAuditStores.newMemoryAccrualAuditStore();
        AccrualAudit item = AccrualAudits.newAccrualAudit("code-52", "name-584");
        store.save(item);
        AccrualAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
