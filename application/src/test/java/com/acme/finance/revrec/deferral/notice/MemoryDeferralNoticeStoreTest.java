package com.acme.finance.revrec.deferral.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDeferralNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        DeferralNoticeStore store = DeferralNoticeStores.newMemoryDeferralNoticeStore();
        DeferralNotice item = DeferralNotices.newDeferralNotice("code-91", "label-533");
        store.save(item);
        DeferralNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
