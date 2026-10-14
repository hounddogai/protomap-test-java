package com.acme.finance.spendctl.approvalchain.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainRuleTest {
    @Test
    void startsInDraft() {
        ApprovalChainRule item = ApprovalChainRules.newApprovalChainRule("code-287", "title-949");
        assertEquals(ApprovalChainRuleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        ApprovalChainRule item = ApprovalChainRules.newApprovalChainRule("code-287", "title-949");
        try {
            item.moveTo(ApprovalChainRuleStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainRuleStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ApprovalChainRule item = ApprovalChainRules.newApprovalChainRule("code-287", "title-949");
        item.setStatus(ApprovalChainRuleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainRuleStatus.DRAFT), "move");
    }
}
