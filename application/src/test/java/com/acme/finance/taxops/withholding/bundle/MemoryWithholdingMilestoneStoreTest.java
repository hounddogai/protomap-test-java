package com.acme.finance.taxops.withholding.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWithholdingMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        WithholdingMilestoneStore store = WithholdingMilestoneStores.newMemoryWithholdingMilestoneStore();
        WithholdingMilestone item = WithholdingMilestones.newWithholdingMilestone("code-770", "title-449");
        store.save(item);
        WithholdingMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
