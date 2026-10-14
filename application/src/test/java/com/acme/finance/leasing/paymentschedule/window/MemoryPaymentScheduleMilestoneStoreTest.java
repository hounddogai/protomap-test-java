package com.acme.finance.leasing.paymentschedule.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPaymentScheduleMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        PaymentScheduleMilestoneStore store = PaymentScheduleMilestoneStores.newMemoryPaymentScheduleMilestoneStore();
        PaymentScheduleMilestone item = PaymentScheduleMilestones.newPaymentScheduleMilestone("code-886", "label-798");
        store.save(item);
        PaymentScheduleMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
