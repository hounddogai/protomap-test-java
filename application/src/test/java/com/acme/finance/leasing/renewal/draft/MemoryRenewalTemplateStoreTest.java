package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRenewalTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        RenewalTemplateStore store = RenewalTemplateStores.newMemoryRenewalTemplateStore();
        RenewalTemplate item = RenewalTemplates.newRenewalTemplate("code-180", "title-843");
        store.save(item);
        RenewalTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
