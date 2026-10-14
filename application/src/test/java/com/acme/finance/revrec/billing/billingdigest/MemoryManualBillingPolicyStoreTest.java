package com.acme.finance.revrec.billing.billingdigest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualBillingPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualBillingPolicyStore store = ManualBillingPolicyStores.newMemoryManualBillingPolicyStore();
        ManualBillingPolicy item = ManualBillingPolicies.newManualBillingPolicy("code-728", "title-37");
        store.save(item);
        ManualBillingPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
