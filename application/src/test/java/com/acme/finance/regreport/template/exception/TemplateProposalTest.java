package com.acme.finance.regreport.template.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateProposalTest {
    @Test
    void startsInIdle() {
        TemplateProposal item = TemplateProposals.newTemplateProposal("code-393", "label-56");
        assertEquals(TemplateProposalStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        TemplateProposal item = TemplateProposals.newTemplateProposal("code-393", "label-56");
        try {
            item.moveTo(TemplateProposalStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateProposalStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        TemplateProposal item = TemplateProposals.newTemplateProposal("code-393", "label-56");
        item.setStatus(TemplateProposalStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateProposalStatus.IDLE), "move");
    }
}
