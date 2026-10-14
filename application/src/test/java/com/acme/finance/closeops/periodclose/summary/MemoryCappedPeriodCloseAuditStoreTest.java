package com.acme.finance.closeops.periodclose.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedPeriodCloseAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedPeriodCloseAuditStore store = CappedPeriodCloseAuditStores.newMemoryCappedPeriodCloseAuditStore();
        CappedPeriodCloseAudit item = CappedPeriodCloseAudits.newCappedPeriodCloseAudit("code-770", "name-283");
        store.save(item);
        CappedPeriodCloseAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
