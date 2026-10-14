package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingStatutoryReturnThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingStatutoryReturnThresholdStore store = RollingStatutoryReturnThresholdStores.newMemoryRollingStatutoryReturnThresholdStore();
        RollingStatutoryReturnThreshold item = RollingStatutoryReturnThresholds.newRollingStatutoryReturnThreshold("code-948", "name-864");
        store.save(item);
        RollingStatutoryReturnThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
