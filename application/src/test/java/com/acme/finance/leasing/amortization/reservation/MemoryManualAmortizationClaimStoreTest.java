package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualAmortizationClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualAmortizationClaimStore store = ManualAmortizationClaimStores.newMemoryManualAmortizationClaimStore();
        ManualAmortizationClaim item = ManualAmortizationClaims.newManualAmortizationClaim("code-993", "label-714");
        store.save(item);
        ManualAmortizationClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
