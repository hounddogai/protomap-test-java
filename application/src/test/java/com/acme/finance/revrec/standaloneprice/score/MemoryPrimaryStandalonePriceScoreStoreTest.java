package com.acme.finance.revrec.standaloneprice.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryStandalonePriceScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryStandalonePriceScoreStore store = PrimaryStandalonePriceScoreStores.newMemoryPrimaryStandalonePriceScoreStore();
        PrimaryStandalonePriceScore item = PrimaryStandalonePriceScores.newPrimaryStandalonePriceScore("code-574", "label-789");
        store.save(item);
        PrimaryStandalonePriceScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
