package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackJournalPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackJournalPolicyStore store = FallbackJournalPolicyStores.newMemoryFallbackJournalPolicyStore();
        FallbackJournalPolicy item = FallbackJournalPolicies.newFallbackJournalPolicy("code-724", "label-518");
        store.save(item);
        FallbackJournalPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
