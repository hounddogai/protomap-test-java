package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryJournalProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        JournalProposalStore store = JournalProposalStores.newMemoryJournalProposalStore();
        JournalProposal item = JournalProposals.newJournalProposal("code-890", "title-934");
        store.save(item);
        JournalProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
