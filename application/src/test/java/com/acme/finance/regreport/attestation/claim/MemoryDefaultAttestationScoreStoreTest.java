package com.acme.finance.regreport.attestation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultAttestationScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultAttestationScoreStore store = DefaultAttestationScoreStores.newMemoryDefaultAttestationScoreStore();
        DefaultAttestationScore item = DefaultAttestationScores.newDefaultAttestationScore("code-194", "title-331");
        store.save(item);
        DefaultAttestationScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
