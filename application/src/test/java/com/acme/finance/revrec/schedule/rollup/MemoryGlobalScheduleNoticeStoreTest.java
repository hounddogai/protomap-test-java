package com.acme.finance.revrec.schedule.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalScheduleNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalScheduleNoticeStore store = GlobalScheduleNoticeStores.newMemoryGlobalScheduleNoticeStore();
        GlobalScheduleNotice item = GlobalScheduleNotices.newGlobalScheduleNotice("code-549", "title-549");
        store.save(item);
        GlobalScheduleNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
