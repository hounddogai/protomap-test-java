package com.acme.finance.leasing.paymentschedule.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPaymentScheduleClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        PaymentScheduleClaimStore store = PaymentScheduleClaimStores.newMemoryPaymentScheduleClaimStore();
        PaymentScheduleClaim item = PaymentScheduleClaims.newPaymentScheduleClaim("code-159", "title-61");
        store.save(item);
        PaymentScheduleClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
