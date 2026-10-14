package com.acme.finance.cashmgmt.sweep.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingSweepNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingSweepNoticeStore store = PendingSweepNoticeStores.newMemoryPendingSweepNoticeStore();
        PendingSweepNotice item = PendingSweepNotices.newPendingSweepNotice("code-765", "name-39");
        store.save(item);
        PendingSweepNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
