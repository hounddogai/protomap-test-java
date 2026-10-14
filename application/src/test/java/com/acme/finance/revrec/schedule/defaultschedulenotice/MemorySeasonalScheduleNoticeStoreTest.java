package com.acme.finance.revrec.schedule.defaultschedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalScheduleNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalScheduleNoticeStore store = SeasonalScheduleNoticeStores.newMemorySeasonalScheduleNoticeStore();
        SeasonalScheduleNotice item = SeasonalScheduleNotices.newSeasonalScheduleNotice("code-458", "label-794");
        store.save(item);
        SeasonalScheduleNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
