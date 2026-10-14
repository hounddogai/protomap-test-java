package com.acme.finance.taxops.taxreturn.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnProposalTest {
    @Test
    void startsInRequested() {
        TaxReturnProposal item = TaxReturnProposals.newTaxReturnProposal("code-94", "name-421");
        assertEquals(TaxReturnProposalStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        TaxReturnProposal item = TaxReturnProposals.newTaxReturnProposal("code-94", "name-421");
        try {
            item.moveTo(TaxReturnProposalStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxReturnProposalStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        TaxReturnProposal item = TaxReturnProposals.newTaxReturnProposal("code-94", "name-421");
        item.setStatus(TaxReturnProposalStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxReturnProposalStatus.REQUESTED), "move");
    }
}
