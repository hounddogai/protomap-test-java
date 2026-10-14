package com.acme.finance.leasing.renewal.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRenewalNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        RenewalNoticeStore store = RenewalNoticeStores.newMemoryRenewalNoticeStore();
        RenewalNotice item = RenewalNotices.newRenewalNotice("code-415", "title-64");
        store.save(item);
        RenewalNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
