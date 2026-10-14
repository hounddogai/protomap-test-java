package com.acme.finance.leasing.paymentschedule.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingPaymentScheduleTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingPaymentScheduleTargetStore store = PendingPaymentScheduleTargetStores.newMemoryPendingPaymentScheduleTargetStore();
        PendingPaymentScheduleTarget item = PendingPaymentScheduleTargets.newPendingPaymentScheduleTarget("code-813", "name-126");
        store.save(item);
        PendingPaymentScheduleTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
