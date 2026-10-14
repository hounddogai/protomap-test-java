package com.acme.finance.leasing.amortization.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAmortizationClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        AmortizationClaimStore store = AmortizationClaimStores.newMemoryAmortizationClaimStore();
        AmortizationClaim item = AmortizationClaims.newAmortizationClaim("code-60", "label-826");
        store.save(item);
        AmortizationClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
