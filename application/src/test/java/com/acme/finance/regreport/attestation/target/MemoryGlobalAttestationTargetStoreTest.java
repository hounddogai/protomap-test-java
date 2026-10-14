package com.acme.finance.regreport.attestation.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalAttestationTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalAttestationTargetStore store = GlobalAttestationTargetStores.newMemoryGlobalAttestationTargetStore();
        GlobalAttestationTarget item = GlobalAttestationTargets.newGlobalAttestationTarget("code-172", "name-738");
        store.save(item);
        GlobalAttestationTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
