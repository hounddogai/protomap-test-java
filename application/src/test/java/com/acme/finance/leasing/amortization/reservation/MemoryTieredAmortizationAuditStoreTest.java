package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredAmortizationAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredAmortizationAuditStore store = TieredAmortizationAuditStores.newMemoryTieredAmortizationAuditStore();
        TieredAmortizationAudit item = TieredAmortizationAudits.newTieredAmortizationAudit("code-876", "title-505");
        store.save(item);
        TieredAmortizationAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
