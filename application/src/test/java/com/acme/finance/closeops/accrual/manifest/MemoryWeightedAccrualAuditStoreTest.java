package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedAccrualAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedAccrualAuditStore store = WeightedAccrualAuditStores.newMemoryWeightedAccrualAuditStore();
        WeightedAccrualAudit item = WeightedAccrualAudits.newWeightedAccrualAudit("code-277", "label-656");
        store.save(item);
        WeightedAccrualAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
