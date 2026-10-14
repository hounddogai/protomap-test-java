package com.acme.finance.revrec.schedule.schedulebatch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedScheduleQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedScheduleQuotaStore store = CappedScheduleQuotaStores.newMemoryCappedScheduleQuotaStore();
        CappedScheduleQuota item = CappedScheduleQuotas.newCappedScheduleQuota("code-73", "title-230");
        store.save(item);
        CappedScheduleQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
