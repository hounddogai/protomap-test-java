package com.acme.finance.closeops.accrual.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAccrualNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        AccrualNoticeStore store = AccrualNoticeStores.newMemoryAccrualNoticeStore();
        AccrualNotice item = AccrualNotices.newAccrualNotice("code-264", "label-823");
        store.save(item);
        AccrualNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
