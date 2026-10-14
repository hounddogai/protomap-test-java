package com.acme.finance.regreport.statutoryreturn.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledStatutoryReturnEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledStatutoryReturnEstimateStore store = ScheduledStatutoryReturnEstimateStores.newMemoryScheduledStatutoryReturnEstimateStore();
        ScheduledStatutoryReturnEstimate item = ScheduledStatutoryReturnEstimates.newScheduledStatutoryReturnEstimate("code-134", "title-994");
        store.save(item);
        ScheduledStatutoryReturnEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
