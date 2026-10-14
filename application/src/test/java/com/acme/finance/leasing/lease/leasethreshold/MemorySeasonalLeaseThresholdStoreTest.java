package com.acme.finance.leasing.lease.leasethreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalLeaseThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalLeaseThresholdStore store = SeasonalLeaseThresholdStores.newMemorySeasonalLeaseThresholdStore();
        SeasonalLeaseThreshold item = SeasonalLeaseThresholds.newSeasonalLeaseThreshold("code-774", "label-954");
        store.save(item);
        SeasonalLeaseThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
