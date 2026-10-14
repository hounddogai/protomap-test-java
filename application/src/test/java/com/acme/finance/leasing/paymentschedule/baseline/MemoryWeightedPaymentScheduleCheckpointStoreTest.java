package com.acme.finance.leasing.paymentschedule.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedPaymentScheduleCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedPaymentScheduleCheckpointStore store = WeightedPaymentScheduleCheckpointStores.newMemoryWeightedPaymentScheduleCheckpointStore();
        WeightedPaymentScheduleCheckpoint item = WeightedPaymentScheduleCheckpoints.newWeightedPaymentScheduleCheckpoint("code-312", "label-789");
        store.save(item);
        WeightedPaymentScheduleCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
