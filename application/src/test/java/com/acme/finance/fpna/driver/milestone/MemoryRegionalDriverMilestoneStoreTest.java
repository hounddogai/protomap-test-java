package com.acme.finance.fpna.driver.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalDriverMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalDriverMilestoneStore store = RegionalDriverMilestoneStores.newMemoryRegionalDriverMilestoneStore();
        RegionalDriverMilestone item = RegionalDriverMilestones.newRegionalDriverMilestone("code-552", "name-709");
        store.save(item);
        RegionalDriverMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
