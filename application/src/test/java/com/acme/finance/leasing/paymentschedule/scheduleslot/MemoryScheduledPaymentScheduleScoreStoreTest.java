package com.acme.finance.leasing.paymentschedule.scheduleslot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledPaymentScheduleScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledPaymentScheduleScoreStore store = ScheduledPaymentScheduleScoreStores.newMemoryScheduledPaymentScheduleScoreStore();
        ScheduledPaymentScheduleScore item = ScheduledPaymentScheduleScores.newScheduledPaymentScheduleScore("code-861", "name-743");
        store.save(item);
        ScheduledPaymentScheduleScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
