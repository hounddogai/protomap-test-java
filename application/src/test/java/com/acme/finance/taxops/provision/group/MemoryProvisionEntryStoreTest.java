package com.acme.finance.taxops.provision.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryProvisionEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        ProvisionEntryStore store = ProvisionEntryStores.newMemoryProvisionEntryStore();
        ProvisionEntry item = ProvisionEntries.newProvisionEntry("code-42", "title-624");
        store.save(item);
        ProvisionEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
