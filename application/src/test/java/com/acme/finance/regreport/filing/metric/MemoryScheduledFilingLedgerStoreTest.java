package com.acme.finance.regreport.filing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledFilingLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledFilingLedgerStore store = ScheduledFilingLedgerStores.newMemoryScheduledFilingLedgerStore();
        ScheduledFilingLedger item = ScheduledFilingLedgers.newScheduledFilingLedger("code-97", "title-726");
        store.save(item);
        ScheduledFilingLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
