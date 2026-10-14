package com.acme.finance.closeops.journal.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedJournalAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedJournalAuditStore store = WeightedJournalAuditStores.newMemoryWeightedJournalAuditStore();
        WeightedJournalAudit item = WeightedJournalAudits.newWeightedJournalAudit("code-143", "title-428");
        store.save(item);
        WeightedJournalAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
