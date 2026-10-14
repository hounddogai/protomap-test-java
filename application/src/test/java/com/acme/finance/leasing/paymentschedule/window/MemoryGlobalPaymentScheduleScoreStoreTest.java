package com.acme.finance.leasing.paymentschedule.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalPaymentScheduleScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalPaymentScheduleScoreStore store = GlobalPaymentScheduleScoreStores.newMemoryGlobalPaymentScheduleScoreStore();
        GlobalPaymentScheduleScore item = GlobalPaymentScheduleScores.newGlobalPaymentScheduleScore("code-245", "label-415");
        store.save(item);
        GlobalPaymentScheduleScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
