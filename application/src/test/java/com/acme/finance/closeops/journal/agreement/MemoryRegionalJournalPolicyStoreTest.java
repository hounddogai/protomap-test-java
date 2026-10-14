package com.acme.finance.closeops.journal.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalJournalPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalJournalPolicyStore store = RegionalJournalPolicyStores.newMemoryRegionalJournalPolicyStore();
        RegionalJournalPolicy item = RegionalJournalPolicies.newRegionalJournalPolicy("code-208", "name-568");
        store.save(item);
        RegionalJournalPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
