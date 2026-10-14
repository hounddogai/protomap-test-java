package com.acme.finance.leasing.amortization.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledAmortizationAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledAmortizationAssignmentStore store = ScheduledAmortizationAssignmentStores.newMemoryScheduledAmortizationAssignmentStore();
        ScheduledAmortizationAssignment item = ScheduledAmortizationAssignments.newScheduledAmortizationAssignment("code-913", "title-823");
        store.save(item);
        ScheduledAmortizationAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
