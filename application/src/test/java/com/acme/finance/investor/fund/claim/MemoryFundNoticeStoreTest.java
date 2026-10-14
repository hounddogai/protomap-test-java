package com.acme.finance.investor.fund.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFundNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        FundNoticeStore store = FundNoticeStores.newMemoryFundNoticeStore();
        FundNotice item = FundNotices.newFundNotice("code-369", "label-972");
        store.save(item);
        FundNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
