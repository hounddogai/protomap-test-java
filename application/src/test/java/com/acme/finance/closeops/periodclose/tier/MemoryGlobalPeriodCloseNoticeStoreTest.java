package com.acme.finance.closeops.periodclose.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalPeriodCloseNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalPeriodCloseNoticeStore store = GlobalPeriodCloseNoticeStores.newMemoryGlobalPeriodCloseNoticeStore();
        GlobalPeriodCloseNotice item = GlobalPeriodCloseNotices.newGlobalPeriodCloseNotice("code-813", "title-985");
        store.save(item);
        GlobalPeriodCloseNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
