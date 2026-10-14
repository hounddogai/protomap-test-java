package com.acme.finance.investor.fund.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFundAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        FundAgreementStore store = FundAgreementStores.newMemoryFundAgreementStore();
        FundAgreement item = FundAgreements.newFundAgreement("code-150", "title-189");
        store.save(item);
        FundAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
