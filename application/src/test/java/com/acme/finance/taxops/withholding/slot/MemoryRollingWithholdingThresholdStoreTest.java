package com.acme.finance.taxops.withholding.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingWithholdingThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingWithholdingThresholdStore store = RollingWithholdingThresholdStores.newMemoryRollingWithholdingThresholdStore();
        RollingWithholdingThreshold item = RollingWithholdingThresholds.newRollingWithholdingThreshold("code-300", "name-3");
        store.save(item);
        RollingWithholdingThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
