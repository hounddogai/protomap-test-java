package com.acme.finance.revrec.standaloneprice.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingStandalonePriceScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingStandalonePriceScoreStore store = RollingStandalonePriceScoreStores.newMemoryRollingStandalonePriceScoreStore();
        RollingStandalonePriceScore item = RollingStandalonePriceScores.newRollingStandalonePriceScore("code-93", "name-609");
        store.save(item);
        RollingStandalonePriceScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
