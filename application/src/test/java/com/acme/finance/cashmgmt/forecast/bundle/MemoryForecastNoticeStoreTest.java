package com.acme.finance.cashmgmt.forecast.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryForecastNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        ForecastNoticeStore store = ForecastNoticeStores.newMemoryForecastNoticeStore();
        ForecastNotice item = ForecastNotices.newForecastNotice("code-83", "label-683");
        store.save(item);
        ForecastNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
