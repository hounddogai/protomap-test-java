package com.acme.finance.credit.limitbreach.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingLimitBreachMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingLimitBreachMilestoneStore store = RollingLimitBreachMilestoneStores.newMemoryRollingLimitBreachMilestoneStore();
        RollingLimitBreachMilestone item = RollingLimitBreachMilestones.newRollingLimitBreachMilestone("code-682", "title-558");
        store.save(item);
        RollingLimitBreachMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
