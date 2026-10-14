package com.acme.finance.closeops.consolidation.consolidationtarget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryConsolidationBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        ConsolidationBudgetStore store = ConsolidationBudgetStores.newMemoryConsolidationBudgetStore();
        ConsolidationBudget item = ConsolidationBudgets.newConsolidationBudget("code-939", "name-415");
        store.save(item);
        ConsolidationBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
