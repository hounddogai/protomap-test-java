package com.acme.finance.fpna.driver.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDriverSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        DriverSummaryStore store = DriverSummaryStores.newMemoryDriverSummaryStore();
        DriverSummary item = DriverSummaries.newDriverSummary("code-51", "name-484");
        store.save(item);
        DriverSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
