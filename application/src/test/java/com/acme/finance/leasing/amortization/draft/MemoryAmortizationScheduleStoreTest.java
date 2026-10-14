package com.acme.finance.leasing.amortization.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAmortizationScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        AmortizationScheduleStore store = AmortizationScheduleStores.newMemoryAmortizationScheduleStore();
        AmortizationSchedule item = AmortizationSchedules.newAmortizationSchedule("code-723", "title-22");
        store.save(item);
        AmortizationSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
