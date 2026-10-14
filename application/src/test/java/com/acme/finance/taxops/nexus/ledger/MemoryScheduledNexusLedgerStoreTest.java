package com.acme.finance.taxops.nexus.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledNexusLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledNexusLedgerStore store = ScheduledNexusLedgerStores.newMemoryScheduledNexusLedgerStore();
        ScheduledNexusLedger item = ScheduledNexusLedgers.newScheduledNexusLedger("code-798", "label-122");
        store.save(item);
        ScheduledNexusLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
