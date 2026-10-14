package com.acme.finance.leasing.amortization.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAmortizationPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        AmortizationPolicyStore store = AmortizationPolicyStores.newMemoryAmortizationPolicyStore();
        AmortizationPolicy item = AmortizationPolicies.newAmortizationPolicy("code-751", "name-284");
        store.save(item);
        AmortizationPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
