package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyAmortizationPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyAmortizationPolicyStore store = LegacyAmortizationPolicyStores.newMemoryLegacyAmortizationPolicyStore();
        LegacyAmortizationPolicy item = LegacyAmortizationPolicies.newLegacyAmortizationPolicy("code-236", "label-244");
        store.save(item);
        LegacyAmortizationPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
