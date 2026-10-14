package com.acme.finance.leasing.paymentschedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPaymentScheduleGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        PaymentScheduleGroupStore store = PaymentScheduleGroupStores.newMemoryPaymentScheduleGroupStore();
        PaymentScheduleGroup item = PaymentScheduleGroups.newPaymentScheduleGroup("code-758", "label-529");
        store.save(item);
        PaymentScheduleGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
