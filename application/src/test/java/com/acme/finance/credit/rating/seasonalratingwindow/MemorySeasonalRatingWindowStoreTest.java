package com.acme.finance.credit.rating.seasonalratingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalRatingWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalRatingWindowStore store = SeasonalRatingWindowStores.newMemorySeasonalRatingWindowStore();
        SeasonalRatingWindow item = SeasonalRatingWindows.newSeasonalRatingWindow("code-766", "title-89");
        store.save(item);
        SeasonalRatingWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
