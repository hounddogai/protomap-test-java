package com.acme.finance.fpna.driver.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalDriverNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalDriverNoticeStore store = GlobalDriverNoticeStores.newMemoryGlobalDriverNoticeStore();
        GlobalDriverNotice item = GlobalDriverNotices.newGlobalDriverNotice("code-775", "label-247");
        store.save(item);
        GlobalDriverNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
