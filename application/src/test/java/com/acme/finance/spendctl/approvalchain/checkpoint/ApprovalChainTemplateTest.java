package com.acme.finance.spendctl.approvalchain.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainTemplateTest {
    @Test
    void startsInRequested() {
        ApprovalChainTemplate item = ApprovalChainTemplates.newApprovalChainTemplate("code-49", "name-970");
        assertEquals(ApprovalChainTemplateStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        ApprovalChainTemplate item = ApprovalChainTemplates.newApprovalChainTemplate("code-49", "name-970");
        try {
            item.moveTo(ApprovalChainTemplateStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainTemplateStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ApprovalChainTemplate item = ApprovalChainTemplates.newApprovalChainTemplate("code-49", "name-970");
        item.setStatus(ApprovalChainTemplateStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainTemplateStatus.REQUESTED), "move");
    }
}
