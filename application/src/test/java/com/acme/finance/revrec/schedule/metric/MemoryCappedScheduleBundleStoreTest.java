package com.acme.finance.revrec.schedule.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedScheduleBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedScheduleBundleStore store = CappedScheduleBundleStores.newMemoryCappedScheduleBundleStore();
        CappedScheduleBundle item = CappedScheduleBundles.newCappedScheduleBundle("code-115", "title-391");
        store.save(item);
        CappedScheduleBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
