package com.acme.finance.leasing.paymentschedule.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPaymentScheduleScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        PaymentScheduleScoreStore store = PaymentScheduleScoreStores.newMemoryPaymentScheduleScoreStore();
        PaymentScheduleScore item = PaymentScheduleScores.newPaymentScheduleScore("code-844", "title-500");
        store.save(item);
        PaymentScheduleScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
