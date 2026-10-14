package com.acme.finance.leasing.paymentschedule.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPaymentScheduleAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        PaymentScheduleAllocationStore store = PaymentScheduleAllocationStores.newMemoryPaymentScheduleAllocationStore();
        PaymentScheduleAllocation item = PaymentScheduleAllocations.newPaymentScheduleAllocation("code-21", "label-388");
        store.save(item);
        PaymentScheduleAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
