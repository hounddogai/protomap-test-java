package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTemplateNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        TemplateNoticeStore store = TemplateNoticeStores.newMemoryTemplateNoticeStore();
        TemplateNotice item = TemplateNotices.newTemplateNotice("code-810", "title-279");
        store.save(item);
        TemplateNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
