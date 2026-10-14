package com.acme.finance.leasing.renewal.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyRenewalCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyRenewalCycleStore store = LegacyRenewalCycleStores.newMemoryLegacyRenewalCycleStore();
        LegacyRenewalCycle item = LegacyRenewalCycles.newLegacyRenewalCycle("code-496", "label-836");
        store.save(item);
        LegacyRenewalCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
