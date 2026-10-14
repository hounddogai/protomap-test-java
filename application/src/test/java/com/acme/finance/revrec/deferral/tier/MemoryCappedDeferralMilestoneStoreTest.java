package com.acme.finance.revrec.deferral.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedDeferralMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedDeferralMilestoneStore store = CappedDeferralMilestoneStores.newMemoryCappedDeferralMilestoneStore();
        CappedDeferralMilestone item = CappedDeferralMilestones.newCappedDeferralMilestone("code-943", "label-707");
        store.save(item);
        CappedDeferralMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
