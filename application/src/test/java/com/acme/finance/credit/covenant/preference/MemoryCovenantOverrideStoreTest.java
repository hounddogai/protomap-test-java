package com.acme.finance.credit.covenant.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCovenantOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        CovenantOverrideStore store = CovenantOverrideStores.newMemoryCovenantOverrideStore();
        CovenantOverride item = CovenantOverrides.newCovenantOverride("code-771", "label-392");
        store.save(item);
        CovenantOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
