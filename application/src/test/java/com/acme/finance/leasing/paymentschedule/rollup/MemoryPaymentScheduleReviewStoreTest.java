package com.acme.finance.leasing.paymentschedule.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPaymentScheduleReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        PaymentScheduleReviewStore store = PaymentScheduleReviewStores.newMemoryPaymentScheduleReviewStore();
        PaymentScheduleReview item = PaymentScheduleReviews.newPaymentScheduleReview("code-744", "title-649");
        store.save(item);
        PaymentScheduleReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
