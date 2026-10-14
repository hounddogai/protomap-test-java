package com.acme.finance.regreport.attestation.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAttestationScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        AttestationScheduleStore store = AttestationScheduleStores.newMemoryAttestationScheduleStore();
        AttestationSchedule item = AttestationSchedules.newAttestationSchedule("code-891", "label-429");
        store.save(item);
        AttestationSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
