package com.acme.finance.regreport.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalFilingEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalFilingEstimateStore store = SeasonalFilingEstimateStores.newMemorySeasonalFilingEstimateStore();
        SeasonalFilingEstimate item = SeasonalFilingEstimates.newSeasonalFilingEstimate("code-797", "title-62");
        store.save(item);
        SeasonalFilingEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
