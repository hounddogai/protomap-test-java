package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCapitalCallNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        CapitalCallNoticeStore store = CapitalCallNoticeStores.newMemoryCapitalCallNoticeStore();
        CapitalCallNotice item = CapitalCallNotices.newCapitalCallNotice("code-613", "label-358");
        store.save(item);
        CapitalCallNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
