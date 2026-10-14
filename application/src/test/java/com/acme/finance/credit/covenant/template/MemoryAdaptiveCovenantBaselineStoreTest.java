package com.acme.finance.credit.covenant.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveCovenantBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveCovenantBaselineStore store = AdaptiveCovenantBaselineStores.newMemoryAdaptiveCovenantBaselineStore();
        AdaptiveCovenantBaseline item = AdaptiveCovenantBaselines.newAdaptiveCovenantBaseline("code-581", "title-337");
        store.save(item);
        AdaptiveCovenantBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
