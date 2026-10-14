package com.acme.finance.taxops.withholding.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalWithholdingThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalWithholdingThresholdStore store = GlobalWithholdingThresholdStores.newMemoryGlobalWithholdingThresholdStore();
        GlobalWithholdingThreshold item = GlobalWithholdingThresholds.newGlobalWithholdingThreshold("code-992", "name-810");
        store.save(item);
        GlobalWithholdingThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
