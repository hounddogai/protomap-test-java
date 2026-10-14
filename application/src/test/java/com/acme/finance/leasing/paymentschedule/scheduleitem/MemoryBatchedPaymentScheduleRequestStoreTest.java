package com.acme.finance.leasing.paymentschedule.scheduleitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedPaymentScheduleRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedPaymentScheduleRequestStore store = BatchedPaymentScheduleRequestStores.newMemoryBatchedPaymentScheduleRequestStore();
        BatchedPaymentScheduleRequest item = BatchedPaymentScheduleRequests.newBatchedPaymentScheduleRequest("code-522", "label-951");
        store.save(item);
        BatchedPaymentScheduleRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
