package com.acme.finance.revrec.schedule.pendingschedulebatch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduleProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduleProposalStore store = ScheduleProposalStores.newMemoryScheduleProposalStore();
        ScheduleProposal item = ScheduleProposals.newScheduleProposal("code-91", "label-25");
        store.save(item);
        ScheduleProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
