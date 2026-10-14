package com.acme.finance.cashmgmt.liquidity.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLiquidityBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        LiquidityBudgetStore store = LiquidityBudgetStores.newMemoryLiquidityBudgetStore();
        LiquidityBudget item = LiquidityBudgets.newLiquidityBudget("code-832", "title-130");
        store.save(item);
        LiquidityBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
