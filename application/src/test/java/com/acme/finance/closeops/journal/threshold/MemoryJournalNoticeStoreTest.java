package com.acme.finance.closeops.journal.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryJournalNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        JournalNoticeStore store = JournalNoticeStores.newMemoryJournalNoticeStore();
        JournalNotice item = JournalNotices.newJournalNotice("code-483", "title-70");
        store.save(item);
        JournalNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
