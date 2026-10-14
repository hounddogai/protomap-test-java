package com.acme.finance.cashmgmt.cashposition.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCashPositionAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        CashPositionAuditStore store = CashPositionAuditStores.newMemoryCashPositionAuditStore();
        CashPositionAudit item = CashPositionAudits.newCashPositionAudit("code-570", "name-662");
        store.save(item);
        CashPositionAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
