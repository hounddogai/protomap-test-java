package com.acme.finance.leasing.amortization.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAmortizationNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        AmortizationNoticeStore store = AmortizationNoticeStores.newMemoryAmortizationNoticeStore();
        AmortizationNotice item = AmortizationNotices.newAmortizationNotice("code-332", "label-923");
        store.save(item);
        AmortizationNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
