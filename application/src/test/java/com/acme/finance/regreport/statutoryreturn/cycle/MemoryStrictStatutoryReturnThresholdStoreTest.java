package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictStatutoryReturnThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictStatutoryReturnThresholdStore store = StrictStatutoryReturnThresholdStores.newMemoryStrictStatutoryReturnThresholdStore();
        StrictStatutoryReturnThreshold item = StrictStatutoryReturnThresholds.newStrictStatutoryReturnThreshold("code-556", "title-740");
        store.save(item);
        StrictStatutoryReturnThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
