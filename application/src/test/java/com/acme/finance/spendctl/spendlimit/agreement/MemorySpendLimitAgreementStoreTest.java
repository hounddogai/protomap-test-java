package com.acme.finance.spendctl.spendlimit.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySpendLimitAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        SpendLimitAgreementStore store = SpendLimitAgreementStores.newMemorySpendLimitAgreementStore();
        SpendLimitAgreement item = SpendLimitAgreements.newSpendLimitAgreement("code-216", "label-100");
        store.save(item);
        SpendLimitAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
