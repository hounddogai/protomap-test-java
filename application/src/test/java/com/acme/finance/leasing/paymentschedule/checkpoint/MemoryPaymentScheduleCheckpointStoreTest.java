package com.acme.finance.leasing.paymentschedule.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPaymentScheduleCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        PaymentScheduleCheckpointStore store = PaymentScheduleCheckpointStores.newMemoryPaymentScheduleCheckpointStore();
        PaymentScheduleCheckpoint item = PaymentScheduleCheckpoints.newPaymentScheduleCheckpoint("code-964", "title-949");
        store.save(item);
        PaymentScheduleCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
