package com.acme.finance.closeops.reconciliation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReconciliationQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        ReconciliationQuotaStore store = ReconciliationQuotaStores.newMemoryReconciliationQuotaStore();
        ReconciliationQuota item = ReconciliationQuotas.newReconciliationQuota("code-848", "label-530");
        store.save(item);
        ReconciliationQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
