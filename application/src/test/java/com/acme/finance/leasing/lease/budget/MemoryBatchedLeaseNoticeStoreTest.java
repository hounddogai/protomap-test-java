package com.acme.finance.leasing.lease.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedLeaseNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedLeaseNoticeStore store = BatchedLeaseNoticeStores.newMemoryBatchedLeaseNoticeStore();
        BatchedLeaseNotice item = BatchedLeaseNotices.newBatchedLeaseNotice("code-269", "label-618");
        store.save(item);
        BatchedLeaseNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
