package com.acme.finance.leasing.paymentschedule.schedulerequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingPaymentScheduleRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingPaymentScheduleRequestStore store = PendingPaymentScheduleRequestStores.newMemoryPendingPaymentScheduleRequestStore();
        PendingPaymentScheduleRequest item = PendingPaymentScheduleRequests.newPendingPaymentScheduleRequest("code-919", "title-801");
        store.save(item);
        PendingPaymentScheduleRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
