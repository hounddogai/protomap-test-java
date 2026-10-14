package com.acme.finance.regreport.filing.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingNoticeStore store = FilingNoticeStores.newMemoryFilingNoticeStore();
        FilingNotice item = FilingNotices.newFilingNotice("code-558", "name-563");
        store.save(item);
        FilingNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
