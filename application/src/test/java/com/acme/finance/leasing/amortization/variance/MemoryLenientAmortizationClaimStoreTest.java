package com.acme.finance.leasing.amortization.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientAmortizationClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientAmortizationClaimStore store = LenientAmortizationClaimStores.newMemoryLenientAmortizationClaimStore();
        LenientAmortizationClaim item = LenientAmortizationClaims.newLenientAmortizationClaim("code-986", "label-632");
        store.save(item);
        LenientAmortizationClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
