package com.acme.finance.investor.nav.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryNavNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        NavNoticeStore store = NavNoticeStores.newMemoryNavNoticeStore();
        NavNotice item = NavNotices.newNavNotice("code-481", "label-553");
        store.save(item);
        NavNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
