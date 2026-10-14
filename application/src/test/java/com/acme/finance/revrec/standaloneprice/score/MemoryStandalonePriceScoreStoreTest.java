package com.acme.finance.revrec.standaloneprice.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStandalonePriceScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        StandalonePriceScoreStore store = StandalonePriceScoreStores.newMemoryStandalonePriceScoreStore();
        StandalonePriceScore item = StandalonePriceScores.newStandalonePriceScore("code-238", "title-688");
        store.save(item);
        StandalonePriceScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
