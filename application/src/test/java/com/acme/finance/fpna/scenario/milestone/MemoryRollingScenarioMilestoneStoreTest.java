package com.acme.finance.fpna.scenario.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingScenarioMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingScenarioMilestoneStore store = RollingScenarioMilestoneStores.newMemoryRollingScenarioMilestoneStore();
        RollingScenarioMilestone item = RollingScenarioMilestones.newRollingScenarioMilestone("code-923", "label-159");
        store.save(item);
        RollingScenarioMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
