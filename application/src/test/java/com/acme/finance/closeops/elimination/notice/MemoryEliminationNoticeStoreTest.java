package com.acme.finance.closeops.elimination.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryEliminationNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        EliminationNoticeStore store = EliminationNoticeStores.newMemoryEliminationNoticeStore();
        EliminationNotice item = EliminationNotices.newEliminationNotice("code-594", "label-134");
        store.save(item);
        EliminationNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
