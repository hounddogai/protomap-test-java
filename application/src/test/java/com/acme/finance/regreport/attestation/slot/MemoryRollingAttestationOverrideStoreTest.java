package com.acme.finance.regreport.attestation.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingAttestationOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingAttestationOverrideStore store = RollingAttestationOverrideStores.newMemoryRollingAttestationOverrideStore();
        RollingAttestationOverride item = RollingAttestationOverrides.newRollingAttestationOverride("code-843", "name-378");
        store.save(item);
        RollingAttestationOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
