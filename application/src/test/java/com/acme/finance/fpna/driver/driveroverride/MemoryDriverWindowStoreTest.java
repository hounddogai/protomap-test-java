package com.acme.finance.fpna.driver.driveroverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDriverWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        DriverWindowStore store = DriverWindowStores.newMemoryDriverWindowStore();
        DriverWindow item = DriverWindows.newDriverWindow("code-564", "label-364");
        store.save(item);
        DriverWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
