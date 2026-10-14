package com.acme.finance.taxops.provision.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryProvisionBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        ProvisionBudgetStore store = ProvisionBudgetStores.newMemoryProvisionBudgetStore();
        ProvisionBudget item = ProvisionBudgets.newProvisionBudget("code-420", "name-297");
        store.save(item);
        ProvisionBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
