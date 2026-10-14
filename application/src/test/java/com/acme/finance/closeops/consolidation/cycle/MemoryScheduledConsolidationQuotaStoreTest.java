package com.acme.finance.closeops.consolidation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledConsolidationQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledConsolidationQuotaStore store = ScheduledConsolidationQuotaStores.newMemoryScheduledConsolidationQuotaStore();
        ScheduledConsolidationQuota item = ScheduledConsolidationQuotas.newScheduledConsolidationQuota("code-22", "label-412");
        store.save(item);
        ScheduledConsolidationQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
