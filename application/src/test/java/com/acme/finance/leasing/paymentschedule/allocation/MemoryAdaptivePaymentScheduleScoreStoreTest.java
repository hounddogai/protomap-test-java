package com.acme.finance.leasing.paymentschedule.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptivePaymentScheduleScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptivePaymentScheduleScoreStore store = AdaptivePaymentScheduleScoreStores.newMemoryAdaptivePaymentScheduleScoreStore();
        AdaptivePaymentScheduleScore item = AdaptivePaymentScheduleScores.newAdaptivePaymentScheduleScore("code-651", "title-930");
        store.save(item);
        AdaptivePaymentScheduleScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
