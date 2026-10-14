package com.acme.finance.regreport.statutoryreturn.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalStatutoryReturnTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalStatutoryReturnTargetStore store = RegionalStatutoryReturnTargetStores.newMemoryRegionalStatutoryReturnTargetStore();
        RegionalStatutoryReturnTarget item = RegionalStatutoryReturnTargets.newRegionalStatutoryReturnTarget("code-711", "label-822");
        store.save(item);
        RegionalStatutoryReturnTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
