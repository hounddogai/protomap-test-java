package com.acme.finance.leasing.amortization.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAmortizationAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        AmortizationAuditStore store = AmortizationAuditStores.newMemoryAmortizationAuditStore();
        AmortizationAudit item = AmortizationAudits.newAmortizationAudit("code-814", "title-53");
        store.save(item);
        AmortizationAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
