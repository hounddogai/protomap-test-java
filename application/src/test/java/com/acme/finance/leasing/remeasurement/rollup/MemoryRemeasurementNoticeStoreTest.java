package com.acme.finance.leasing.remeasurement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRemeasurementNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        RemeasurementNoticeStore store = RemeasurementNoticeStores.newMemoryRemeasurementNoticeStore();
        RemeasurementNotice item = RemeasurementNotices.newRemeasurementNotice("code-485", "name-562");
        store.save(item);
        RemeasurementNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
