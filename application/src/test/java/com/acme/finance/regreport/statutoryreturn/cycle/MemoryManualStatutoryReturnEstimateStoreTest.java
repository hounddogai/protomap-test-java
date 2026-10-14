package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualStatutoryReturnEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualStatutoryReturnEstimateStore store = ManualStatutoryReturnEstimateStores.newMemoryManualStatutoryReturnEstimateStore();
        ManualStatutoryReturnEstimate item = ManualStatutoryReturnEstimates.newManualStatutoryReturnEstimate("code-519", "name-481");
        store.save(item);
        ManualStatutoryReturnEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
