package com.acme.finance.taxops.provision.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryProvisionWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        ProvisionWindowStore store = ProvisionWindowStores.newMemoryProvisionWindowStore();
        ProvisionWindow item = ProvisionWindows.newProvisionWindow("code-246", "title-796");
        store.save(item);
        ProvisionWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
