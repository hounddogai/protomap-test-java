package com.acme.finance.taxops.filing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingNoticeStore store = FilingNoticeStores.newMemoryFilingNoticeStore();
        FilingNotice item = FilingNotices.newFilingNotice("code-539", "label-95");
        store.save(item);
        FilingNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
