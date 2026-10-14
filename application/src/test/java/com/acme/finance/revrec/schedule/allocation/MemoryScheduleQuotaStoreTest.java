package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduleQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduleQuotaStore store = ScheduleQuotaStores.newMemoryScheduleQuotaStore();
        ScheduleQuota item = ScheduleQuotas.newScheduleQuota("code-221", "title-663");
        store.save(item);
        ScheduleQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
