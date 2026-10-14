package com.acme.finance.regreport.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalFilingReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalFilingReservationStore store = SeasonalFilingReservationStores.newMemorySeasonalFilingReservationStore();
        SeasonalFilingReservation item = SeasonalFilingReservations.newSeasonalFilingReservation("code-620", "label-404");
        store.save(item);
        SeasonalFilingReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
