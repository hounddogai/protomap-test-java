package com.acme.finance.investor.fund.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFundDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        FundDraftStore store = FundDraftStores.newMemoryFundDraftStore();
        FundDraft item = FundDrafts.newFundDraft("code-38", "title-162");
        store.save(item);
        FundDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
