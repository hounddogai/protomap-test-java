package com.acme.finance.investor.fund.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalFundClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalFundClaimStore store = RegionalFundClaimStores.newMemoryRegionalFundClaimStore();
        RegionalFundClaim item = RegionalFundClaims.newRegionalFundClaim("code-935", "title-950");
        store.save(item);
        RegionalFundClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
