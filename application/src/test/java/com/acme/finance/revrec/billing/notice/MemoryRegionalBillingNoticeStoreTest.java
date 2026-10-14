package com.acme.finance.revrec.billing.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalBillingNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalBillingNoticeStore store = RegionalBillingNoticeStores.newMemoryRegionalBillingNoticeStore();
        RegionalBillingNotice item = RegionalBillingNotices.newRegionalBillingNotice("code-203", "name-529");
        store.save(item);
        RegionalBillingNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
