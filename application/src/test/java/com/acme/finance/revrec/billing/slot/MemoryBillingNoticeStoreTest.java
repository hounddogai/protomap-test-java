package com.acme.finance.revrec.billing.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBillingNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        BillingNoticeStore store = BillingNoticeStores.newMemoryBillingNoticeStore();
        BillingNotice item = BillingNotices.newBillingNotice("code-516", "title-278");
        store.save(item);
        BillingNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
