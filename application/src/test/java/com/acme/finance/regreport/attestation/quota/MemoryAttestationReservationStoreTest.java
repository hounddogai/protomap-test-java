package com.acme.finance.regreport.attestation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAttestationReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        AttestationReservationStore store = AttestationReservationStores.newMemoryAttestationReservationStore();
        AttestationReservation item = AttestationReservations.newAttestationReservation("code-590", "title-786");
        store.save(item);
        AttestationReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
