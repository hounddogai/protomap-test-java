package com.acme.finance.closeops.consolidation.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryConsolidationPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        ConsolidationPreferenceStore store = ConsolidationPreferenceStores.newMemoryConsolidationPreferenceStore();
        ConsolidationPreference item = ConsolidationPreferences.newConsolidationPreference("code-157", "name-861");
        store.save(item);
        ConsolidationPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
