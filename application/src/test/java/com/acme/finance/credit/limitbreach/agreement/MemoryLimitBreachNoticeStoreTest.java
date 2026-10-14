package com.acme.finance.credit.limitbreach.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLimitBreachNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        LimitBreachNoticeStore store = LimitBreachNoticeStores.newMemoryLimitBreachNoticeStore();
        LimitBreachNotice item = LimitBreachNotices.newLimitBreachNotice("code-380", "label-214");
        store.save(item);
        LimitBreachNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
