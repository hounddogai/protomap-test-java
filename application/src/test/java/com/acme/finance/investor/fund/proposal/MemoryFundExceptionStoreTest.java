package com.acme.finance.investor.fund.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFundExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        FundExceptionStore store = FundExceptionStores.newMemoryFundExceptionStore();
        FundException item = FundExceptions.newFundException("code-800", "label-48");
        store.save(item);
        FundException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
