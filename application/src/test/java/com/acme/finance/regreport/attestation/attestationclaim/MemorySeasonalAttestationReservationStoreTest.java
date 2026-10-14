package com.acme.finance.regreport.attestation.attestationclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalAttestationReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalAttestationReservationStore store = SeasonalAttestationReservationStores.newMemorySeasonalAttestationReservationStore();
        SeasonalAttestationReservation item = SeasonalAttestationReservations.newSeasonalAttestationReservation("code-28", "name-939");
        store.save(item);
        SeasonalAttestationReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
