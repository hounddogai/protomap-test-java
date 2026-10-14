package com.acme.finance.credit.creditline.linemilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackCreditLineMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackCreditLineMilestoneStore store = FallbackCreditLineMilestoneStores.newMemoryFallbackCreditLineMilestoneStore();
        FallbackCreditLineMilestone item = FallbackCreditLineMilestones.newFallbackCreditLineMilestone("code-11", "label-64");
        store.save(item);
        FallbackCreditLineMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
