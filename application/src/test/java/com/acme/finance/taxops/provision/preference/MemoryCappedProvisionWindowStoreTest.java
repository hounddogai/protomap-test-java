package com.acme.finance.taxops.provision.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedProvisionWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedProvisionWindowStore store = CappedProvisionWindowStores.newMemoryCappedProvisionWindowStore();
        CappedProvisionWindow item = CappedProvisionWindows.newCappedProvisionWindow("code-349", "title-132");
        store.save(item);
        CappedProvisionWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
