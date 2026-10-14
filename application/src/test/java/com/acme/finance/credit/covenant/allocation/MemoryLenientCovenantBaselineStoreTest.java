package com.acme.finance.credit.covenant.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientCovenantBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientCovenantBaselineStore store = LenientCovenantBaselineStores.newMemoryLenientCovenantBaselineStore();
        LenientCovenantBaseline item = LenientCovenantBaselines.newLenientCovenantBaseline("code-818", "name-919");
        store.save(item);
        LenientCovenantBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
