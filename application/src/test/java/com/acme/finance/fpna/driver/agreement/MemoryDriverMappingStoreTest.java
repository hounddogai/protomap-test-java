package com.acme.finance.fpna.driver.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDriverMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        DriverMappingStore store = DriverMappingStores.newMemoryDriverMappingStore();
        DriverMapping item = DriverMappings.newDriverMapping("code-871", "title-489");
        store.save(item);
        DriverMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
