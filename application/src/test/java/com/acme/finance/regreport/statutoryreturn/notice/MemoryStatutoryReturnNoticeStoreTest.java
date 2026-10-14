package com.acme.finance.regreport.statutoryreturn.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStatutoryReturnNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        StatutoryReturnNoticeStore store = StatutoryReturnNoticeStores.newMemoryStatutoryReturnNoticeStore();
        StatutoryReturnNotice item = StatutoryReturnNotices.newStatutoryReturnNotice("code-303", "name-976");
        store.save(item);
        StatutoryReturnNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
