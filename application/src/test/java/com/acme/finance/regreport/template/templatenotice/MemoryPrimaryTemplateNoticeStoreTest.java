package com.acme.finance.regreport.template.templatenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryTemplateNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryTemplateNoticeStore store = PrimaryTemplateNoticeStores.newMemoryPrimaryTemplateNoticeStore();
        PrimaryTemplateNotice item = PrimaryTemplateNotices.newPrimaryTemplateNotice("code-410", "label-334");
        store.save(item);
        PrimaryTemplateNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
