package com.acme.finance.leasing.amortization.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAmortizationAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        AmortizationAllocationStore store = AmortizationAllocationStores.newMemoryAmortizationAllocationStore();
        AmortizationAllocation item = AmortizationAllocations.newAmortizationAllocation("code-273", "title-59");
        store.save(item);
        AmortizationAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
