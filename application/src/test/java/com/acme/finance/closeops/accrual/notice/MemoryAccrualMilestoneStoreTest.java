package com.acme.finance.closeops.accrual.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAccrualMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        AccrualMilestoneStore store = AccrualMilestoneStores.newMemoryAccrualMilestoneStore();
        AccrualMilestone item = AccrualMilestones.newAccrualMilestone("code-807", "label-217");
        store.save(item);
        AccrualMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
