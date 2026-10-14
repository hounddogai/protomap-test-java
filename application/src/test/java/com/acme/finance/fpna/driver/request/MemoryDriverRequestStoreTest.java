package com.acme.finance.fpna.driver.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDriverRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        DriverRequestStore store = DriverRequestStores.newMemoryDriverRequestStore();
        DriverRequest item = DriverRequests.newDriverRequest("code-177", "label-425");
        store.save(item);
        DriverRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
