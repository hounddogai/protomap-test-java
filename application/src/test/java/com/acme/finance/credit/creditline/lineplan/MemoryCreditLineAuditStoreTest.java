package com.acme.finance.credit.creditline.lineplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCreditLineAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        CreditLineAuditStore store = CreditLineAuditStores.newMemoryCreditLineAuditStore();
        CreditLineAudit item = CreditLineAudits.newCreditLineAudit("code-246", "label-947");
        store.save(item);
        CreditLineAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
