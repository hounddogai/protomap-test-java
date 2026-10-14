package com.acme.finance.fpna.driver.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDriverAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        DriverAdjustmentStore store = DriverAdjustmentStores.newMemoryDriverAdjustmentStore();
        DriverAdjustment item = DriverAdjustments.newDriverAdjustment("code-82", "title-128");
        store.save(item);
        DriverAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
