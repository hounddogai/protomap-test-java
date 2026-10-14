package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingJournalAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingJournalAuditStore store = PendingJournalAuditStores.newMemoryPendingJournalAuditStore();
        PendingJournalAudit item = PendingJournalAudits.newPendingJournalAudit("code-835", "name-416");
        store.save(item);
        PendingJournalAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
