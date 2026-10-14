package com.acme.finance.leasing.paymentschedule.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledPaymentScheduleProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledPaymentScheduleProposalStore store = ScheduledPaymentScheduleProposalStores.newMemoryScheduledPaymentScheduleProposalStore();
        ScheduledPaymentScheduleProposal item = ScheduledPaymentScheduleProposals.newScheduledPaymentScheduleProposal("code-409", "name-476");
        store.save(item);
        ScheduledPaymentScheduleProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
