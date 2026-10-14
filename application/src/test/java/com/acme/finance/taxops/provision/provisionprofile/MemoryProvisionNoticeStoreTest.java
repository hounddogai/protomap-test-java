package com.acme.finance.taxops.provision.provisionprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryProvisionNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        ProvisionNoticeStore store = ProvisionNoticeStores.newMemoryProvisionNoticeStore();
        ProvisionNotice item = ProvisionNotices.newProvisionNotice("code-723", "label-916");
        store.save(item);
        ProvisionNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
