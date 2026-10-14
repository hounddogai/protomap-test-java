package com.acme.finance.regreport.attestation.attestationthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAttestationAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        AttestationAdjustmentStore store = AttestationAdjustmentStores.newMemoryAttestationAdjustmentStore();
        AttestationAdjustment item = AttestationAdjustments.newAttestationAdjustment("code-861", "label-448");
        store.save(item);
        AttestationAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
