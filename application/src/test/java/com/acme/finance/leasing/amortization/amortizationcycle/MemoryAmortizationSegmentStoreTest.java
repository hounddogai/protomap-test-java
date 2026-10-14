package com.acme.finance.leasing.amortization.amortizationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAmortizationSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        AmortizationSegmentStore store = AmortizationSegmentStores.newMemoryAmortizationSegmentStore();
        AmortizationSegment item = AmortizationSegments.newAmortizationSegment("code-638", "label-515");
        store.save(item);
        AmortizationSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
