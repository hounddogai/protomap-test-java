package com.acme.finance.taxops.taxlot.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledTaxLotCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledTaxLotCheckpointStore store = ScheduledTaxLotCheckpointStores.newMemoryScheduledTaxLotCheckpointStore();
        ScheduledTaxLotCheckpoint item = ScheduledTaxLotCheckpoints.newScheduledTaxLotCheckpoint("code-368", "title-198");
        store.save(item);
        ScheduledTaxLotCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
