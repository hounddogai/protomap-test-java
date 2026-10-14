package com.acme.finance.revrec.schedule.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduleClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduleClaimStore store = ScheduleClaimStores.newMemoryScheduleClaimStore();
        ScheduleClaim item = ScheduleClaims.newScheduleClaim("code-473", "title-57");
        store.save(item);
        ScheduleClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
