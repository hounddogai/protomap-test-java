package com.acme.finance.taxops.withholding.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedWithholdingBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedWithholdingBundleStore store = WeightedWithholdingBundleStores.newMemoryWeightedWithholdingBundleStore();
        WeightedWithholdingBundle item = WeightedWithholdingBundles.newWeightedWithholdingBundle("code-640", "name-329");
        store.save(item);
        WeightedWithholdingBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
