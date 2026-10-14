package com.acme.finance.leasing.amortization.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAmortizationAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        AmortizationAssignmentStore store = AmortizationAssignmentStores.newMemoryAmortizationAssignmentStore();
        AmortizationAssignment item = AmortizationAssignments.newAmortizationAssignment("code-828", "label-851");
        store.save(item);
        AmortizationAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
