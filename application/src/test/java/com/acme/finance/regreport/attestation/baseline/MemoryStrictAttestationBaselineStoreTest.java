package com.acme.finance.regreport.attestation.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictAttestationBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictAttestationBaselineStore store = StrictAttestationBaselineStores.newMemoryStrictAttestationBaselineStore();
        StrictAttestationBaseline item = StrictAttestationBaselines.newStrictAttestationBaseline("code-95", "label-22");
        store.save(item);
        StrictAttestationBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
