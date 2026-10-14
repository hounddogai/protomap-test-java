package com.acme.finance.revrec.billing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictBillingNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictBillingNoticeStore store = StrictBillingNoticeStores.newMemoryStrictBillingNoticeStore();
        StrictBillingNotice item = StrictBillingNotices.newStrictBillingNotice("code-632", "label-110");
        store.save(item);
        StrictBillingNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
