package com.acme.finance.revrec.schedule.schedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictScheduleNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictScheduleNoticeStore store = StrictScheduleNoticeStores.newMemoryStrictScheduleNoticeStore();
        StrictScheduleNotice item = StrictScheduleNotices.newStrictScheduleNotice("code-556", "title-690");
        store.save(item);
        StrictScheduleNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
