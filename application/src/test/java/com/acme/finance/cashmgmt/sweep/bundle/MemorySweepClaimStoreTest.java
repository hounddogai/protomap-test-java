package com.acme.finance.cashmgmt.sweep.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySweepClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        SweepClaimStore store = SweepClaimStores.newMemorySweepClaimStore();
        SweepClaim item = SweepClaims.newSweepClaim("code-754", "name-635");
        store.save(item);
        SweepClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
