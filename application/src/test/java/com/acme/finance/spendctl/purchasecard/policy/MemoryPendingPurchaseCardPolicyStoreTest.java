package com.acme.finance.spendctl.purchasecard.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingPurchaseCardPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingPurchaseCardPolicyStore store = PendingPurchaseCardPolicyStores.newMemoryPendingPurchaseCardPolicyStore();
        PendingPurchaseCardPolicy item = PendingPurchaseCardPolicies.newPendingPurchaseCardPolicy("code-173", "label-473");
        store.save(item);
        PendingPurchaseCardPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
