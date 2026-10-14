package com.acme.finance.taxops.withholding.withholdingreview;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedWithholdingRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedWithholdingRequestStore store = WeightedWithholdingRequestStores.newMemoryWeightedWithholdingRequestStore();
        WeightedWithholdingRequest item = WeightedWithholdingRequests.newWeightedWithholdingRequest("code-160", "title-659");
        store.save(item);
        WeightedWithholdingRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
