package com.acme.finance.fpna.driver.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalDriverVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalDriverVarianceStore store = SeasonalDriverVarianceStores.newMemorySeasonalDriverVarianceStore();
        SeasonalDriverVariance item = SeasonalDriverVariances.newSeasonalDriverVariance("code-149", "title-252");
        store.save(item);
        SeasonalDriverVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
