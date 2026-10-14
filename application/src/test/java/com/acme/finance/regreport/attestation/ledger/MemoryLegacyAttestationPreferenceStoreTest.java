package com.acme.finance.regreport.attestation.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyAttestationPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyAttestationPreferenceStore store = LegacyAttestationPreferenceStores.newMemoryLegacyAttestationPreferenceStore();
        LegacyAttestationPreference item = LegacyAttestationPreferences.newLegacyAttestationPreference("code-823", "label-221");
        store.save(item);
        LegacyAttestationPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
