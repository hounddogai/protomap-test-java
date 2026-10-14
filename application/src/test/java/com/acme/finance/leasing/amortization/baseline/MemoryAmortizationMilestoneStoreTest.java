package com.acme.finance.leasing.amortization.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAmortizationMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        AmortizationMilestoneStore store = AmortizationMilestoneStores.newMemoryAmortizationMilestoneStore();
        AmortizationMilestone item = AmortizationMilestones.newAmortizationMilestone("code-198", "label-574");
        store.save(item);
        AmortizationMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
