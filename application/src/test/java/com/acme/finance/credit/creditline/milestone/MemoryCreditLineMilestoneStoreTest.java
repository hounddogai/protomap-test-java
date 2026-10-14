package com.acme.finance.credit.creditline.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCreditLineMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        CreditLineMilestoneStore store = CreditLineMilestoneStores.newMemoryCreditLineMilestoneStore();
        CreditLineMilestone item = CreditLineMilestones.newCreditLineMilestone("code-7", "name-505");
        store.save(item);
        CreditLineMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
