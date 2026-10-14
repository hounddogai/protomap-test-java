package com.acme.finance.fpna.allocation.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictAllocationNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictAllocationNoticeStore store = StrictAllocationNoticeStores.newMemoryStrictAllocationNoticeStore();
        StrictAllocationNotice item = StrictAllocationNotices.newStrictAllocationNotice("code-191", "label-124");
        store.save(item);
        StrictAllocationNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
