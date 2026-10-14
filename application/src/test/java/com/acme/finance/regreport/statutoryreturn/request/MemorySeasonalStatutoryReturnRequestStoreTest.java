package com.acme.finance.regreport.statutoryreturn.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalStatutoryReturnRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalStatutoryReturnRequestStore store = SeasonalStatutoryReturnRequestStores.newMemorySeasonalStatutoryReturnRequestStore();
        SeasonalStatutoryReturnRequest item = SeasonalStatutoryReturnRequests.newSeasonalStatutoryReturnRequest("code-925", "title-855");
        store.save(item);
        SeasonalStatutoryReturnRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
