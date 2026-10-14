package com.acme.finance.credit.creditline.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedCreditLineTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedCreditLineTargetStore store = WeightedCreditLineTargetStores.newMemoryWeightedCreditLineTargetStore();
        WeightedCreditLineTarget item = WeightedCreditLineTargets.newWeightedCreditLineTarget("code-845", "label-189");
        store.save(item);
        WeightedCreditLineTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
