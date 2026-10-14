package com.acme.finance.revrec.deferral.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDeferralTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        DeferralTemplateStore store = DeferralTemplateStores.newMemoryDeferralTemplateStore();
        DeferralTemplate item = DeferralTemplates.newDeferralTemplate("code-32", "name-284");
        store.save(item);
        DeferralTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
