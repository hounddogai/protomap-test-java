package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackPurchaseCardPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackPurchaseCardPolicyStore store = FallbackPurchaseCardPolicyStores.newMemoryFallbackPurchaseCardPolicyStore();
        FallbackPurchaseCardPolicy item = FallbackPurchaseCardPolicies.newFallbackPurchaseCardPolicy("code-853", "name-924");
        store.save(item);
        FallbackPurchaseCardPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
