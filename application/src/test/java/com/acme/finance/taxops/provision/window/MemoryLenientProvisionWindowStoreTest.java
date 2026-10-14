package com.acme.finance.taxops.provision.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientProvisionWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientProvisionWindowStore store = LenientProvisionWindowStores.newMemoryLenientProvisionWindowStore();
        LenientProvisionWindow item = LenientProvisionWindows.newLenientProvisionWindow("code-73", "name-753");
        store.save(item);
        LenientProvisionWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
