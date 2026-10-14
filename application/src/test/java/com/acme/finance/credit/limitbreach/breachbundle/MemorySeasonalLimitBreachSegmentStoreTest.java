package com.acme.finance.credit.limitbreach.breachbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalLimitBreachSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalLimitBreachSegmentStore store = SeasonalLimitBreachSegmentStores.newMemorySeasonalLimitBreachSegmentStore();
        SeasonalLimitBreachSegment item = SeasonalLimitBreachSegments.newSeasonalLimitBreachSegment("code-672", "label-872");
        store.save(item);
        SeasonalLimitBreachSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
