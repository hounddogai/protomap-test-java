package com.acme.finance.revrec.deferral.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDeferralBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        DeferralBudgetStore store = DeferralBudgetStores.newMemoryDeferralBudgetStore();
        DeferralBudget item = DeferralBudgets.newDeferralBudget("code-460", "title-107");
        store.save(item);
        DeferralBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
