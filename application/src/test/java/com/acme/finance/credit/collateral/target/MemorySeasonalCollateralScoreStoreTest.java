package com.acme.finance.credit.collateral.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalCollateralScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalCollateralScoreStore store = SeasonalCollateralScoreStores.newMemorySeasonalCollateralScoreStore();
        SeasonalCollateralScore item = SeasonalCollateralScores.newSeasonalCollateralScore("code-288", "name-280");
        store.save(item);
        SeasonalCollateralScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
