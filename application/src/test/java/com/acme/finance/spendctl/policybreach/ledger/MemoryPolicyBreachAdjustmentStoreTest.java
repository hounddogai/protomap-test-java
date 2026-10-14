package com.acme.finance.spendctl.policybreach.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPolicyBreachAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        PolicyBreachAdjustmentStore store = PolicyBreachAdjustmentStores.newMemoryPolicyBreachAdjustmentStore();
        PolicyBreachAdjustment item = PolicyBreachAdjustments.newPolicyBreachAdjustment("code-839", "name-20");
        store.save(item);
        PolicyBreachAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
