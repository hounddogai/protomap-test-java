package com.acme.finance.fpna.variance.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVarianceNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        VarianceNoticeStore store = VarianceNoticeStores.newMemoryVarianceNoticeStore();
        VarianceNotice item = VarianceNotices.newVarianceNotice("code-572", "title-979");
        store.save(item);
        VarianceNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
