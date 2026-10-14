package com.acme.finance.revrec.billing.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingProposalTest {
    @Test
    void startsInPlanned() {
        BillingProposal item = BillingProposals.newBillingProposal("code-631", "title-513");
        assertEquals(BillingProposalStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        BillingProposal item = BillingProposals.newBillingProposal("code-631", "title-513");
        try {
            item.moveTo(BillingProposalStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BillingProposalStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        BillingProposal item = BillingProposals.newBillingProposal("code-631", "title-513");
        item.setStatus(BillingProposalStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BillingProposalStatus.PLANNED), "move");
    }
}
