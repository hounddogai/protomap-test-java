package com.acme.finance.spendctl.policybreach.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedPolicyBreachAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedPolicyBreachAdjustmentStore store = CappedPolicyBreachAdjustmentStores.newMemoryCappedPolicyBreachAdjustmentStore();
        CappedPolicyBreachAdjustment item = CappedPolicyBreachAdjustments.newCappedPolicyBreachAdjustment("code-309", "label-383");
        store.save(item);
        CappedPolicyBreachAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
