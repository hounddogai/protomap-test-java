package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCapitalCallMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        CapitalCallMilestoneStore store = CapitalCallMilestoneStores.newMemoryCapitalCallMilestoneStore();
        CapitalCallMilestone item = CapitalCallMilestones.newCapitalCallMilestone("code-93", "label-143");
        store.save(item);
        CapitalCallMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
