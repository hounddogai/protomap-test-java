package com.acme.finance.closeops.journal.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryJournalLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        JournalLedgerStore store = JournalLedgerStores.newMemoryJournalLedgerStore();
        JournalLedger item = JournalLedgers.newJournalLedger("code-365", "label-748");
        store.save(item);
        JournalLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
