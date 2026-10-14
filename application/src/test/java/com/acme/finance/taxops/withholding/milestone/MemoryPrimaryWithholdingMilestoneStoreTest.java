package com.acme.finance.taxops.withholding.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryWithholdingMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryWithholdingMilestoneStore store = PrimaryWithholdingMilestoneStores.newMemoryPrimaryWithholdingMilestoneStore();
        PrimaryWithholdingMilestone item = PrimaryWithholdingMilestones.newPrimaryWithholdingMilestone("code-588", "label-116");
        store.save(item);
        PrimaryWithholdingMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
