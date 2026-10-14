package com.acme.finance.investor.nav.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackNavRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackNavRuleStore store = FallbackNavRuleStores.newMemoryFallbackNavRuleStore();
        FallbackNavRule item = FallbackNavRules.newFallbackNavRule("code-83", "label-939");
        store.save(item);
        FallbackNavRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
