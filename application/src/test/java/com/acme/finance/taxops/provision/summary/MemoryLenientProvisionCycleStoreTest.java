package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientProvisionCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientProvisionCycleStore store = LenientProvisionCycleStores.newMemoryLenientProvisionCycleStore();
        LenientProvisionCycle item = LenientProvisionCycles.newLenientProvisionCycle("code-433", "name-763");
        store.save(item);
        LenientProvisionCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
