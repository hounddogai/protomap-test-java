package com.acme.finance.fpna.driver.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDriverCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        DriverCycleStore store = DriverCycleStores.newMemoryDriverCycleStore();
        DriverCycle item = DriverCycles.newDriverCycle("code-924", "label-285");
        store.save(item);
        DriverCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
