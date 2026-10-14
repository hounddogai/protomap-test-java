package com.acme.finance.regreport.filing.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingPolicyStore store = FilingPolicyStores.newMemoryFilingPolicyStore();
        FilingPolicy item = FilingPolicies.newFilingPolicy("code-338", "title-633");
        store.save(item);
        FilingPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
