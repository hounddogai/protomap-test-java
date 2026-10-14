package com.acme.finance.revrec.schedule.defaultschedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduleLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduleLedgerStore store = ScheduleLedgerStores.newMemoryScheduleLedgerStore();
        ScheduleLedger item = ScheduleLedgers.newScheduleLedger("code-918", "label-312");
        store.save(item);
        ScheduleLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
