package com.acme.finance.investor.fund.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFundClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        FundClaimStore store = FundClaimStores.newMemoryFundClaimStore();
        FundClaim item = FundClaims.newFundClaim("code-731", "title-338");
        store.save(item);
        FundClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
