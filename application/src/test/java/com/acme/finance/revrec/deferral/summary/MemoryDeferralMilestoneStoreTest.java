package com.acme.finance.revrec.deferral.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDeferralMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        DeferralMilestoneStore store = DeferralMilestoneStores.newMemoryDeferralMilestoneStore();
        DeferralMilestone item = DeferralMilestones.newDeferralMilestone("code-20", "title-245");
        store.save(item);
        DeferralMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
