package com.acme.finance.fpna.driver.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDriverBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        DriverBaselineStore store = DriverBaselineStores.newMemoryDriverBaselineStore();
        DriverBaseline item = DriverBaselines.newDriverBaseline("code-987", "title-967");
        store.save(item);
        DriverBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
