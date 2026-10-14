package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedDeferralTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedDeferralTemplateStore store = CappedDeferralTemplateStores.newMemoryCappedDeferralTemplateStore();
        CappedDeferralTemplate item = CappedDeferralTemplates.newCappedDeferralTemplate("code-505", "name-826");
        store.save(item);
        CappedDeferralTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
