package com.acme.finance.cashmgmt.sweep.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySweepQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        SweepQuotaStore store = SweepQuotaStores.newMemorySweepQuotaStore();
        SweepQuota item = SweepQuotas.newSweepQuota("code-178", "label-683");
        store.save(item);
        SweepQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
