package com.acme.finance.credit.covenant.covenantrecord;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyCovenantTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyCovenantTargetStore store = LegacyCovenantTargetStores.newMemoryLegacyCovenantTargetStore();
        LegacyCovenantTarget item = LegacyCovenantTargets.newLegacyCovenantTarget("code-139", "title-532");
        store.save(item);
        LegacyCovenantTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
