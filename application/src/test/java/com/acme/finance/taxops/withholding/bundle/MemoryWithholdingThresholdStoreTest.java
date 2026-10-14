package com.acme.finance.taxops.withholding.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWithholdingThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        WithholdingThresholdStore store = WithholdingThresholdStores.newMemoryWithholdingThresholdStore();
        WithholdingThreshold item = WithholdingThresholds.newWithholdingThreshold("code-174", "label-279");
        store.save(item);
        WithholdingThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
