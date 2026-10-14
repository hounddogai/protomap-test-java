package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredAmortizationClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredAmortizationClaimStore store = TieredAmortizationClaimStores.newMemoryTieredAmortizationClaimStore();
        TieredAmortizationClaim item = TieredAmortizationClaims.newTieredAmortizationClaim("code-462", "title-53");
        store.save(item);
        TieredAmortizationClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
