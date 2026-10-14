package com.acme.finance.closeops.journal.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalJournalLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalJournalLedgerStore store = RegionalJournalLedgerStores.newMemoryRegionalJournalLedgerStore();
        RegionalJournalLedger item = RegionalJournalLedgers.newRegionalJournalLedger("code-19", "title-43");
        store.save(item);
        RegionalJournalLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
