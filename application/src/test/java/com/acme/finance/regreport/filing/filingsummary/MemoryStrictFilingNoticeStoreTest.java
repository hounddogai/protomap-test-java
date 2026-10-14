package com.acme.finance.regreport.filing.filingsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictFilingNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictFilingNoticeStore store = StrictFilingNoticeStores.newMemoryStrictFilingNoticeStore();
        StrictFilingNotice item = StrictFilingNotices.newStrictFilingNotice("code-698", "title-648");
        store.save(item);
        StrictFilingNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
