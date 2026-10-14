package com.acme.finance.regreport.filing.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingOverrideStore store = FilingOverrideStores.newMemoryFilingOverrideStore();
        FilingOverride item = FilingOverrides.newFilingOverride("code-667", "name-382");
        store.save(item);
        FilingOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
