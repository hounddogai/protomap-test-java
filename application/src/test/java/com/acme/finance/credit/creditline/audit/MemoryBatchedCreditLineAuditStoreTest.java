package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedCreditLineAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedCreditLineAuditStore store = BatchedCreditLineAuditStores.newMemoryBatchedCreditLineAuditStore();
        BatchedCreditLineAudit item = BatchedCreditLineAudits.newBatchedCreditLineAudit("code-292", "label-90");
        store.save(item);
        BatchedCreditLineAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
