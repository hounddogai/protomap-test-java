package com.acme.finance.spendctl.approvalchain.chainassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainPolicyTest {
    @Test
    void startsInPlanned() {
        ApprovalChainPolicy item = ApprovalChainPolicies.newApprovalChainPolicy("code-389", "name-821");
        assertEquals(ApprovalChainPolicyStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        ApprovalChainPolicy item = ApprovalChainPolicies.newApprovalChainPolicy("code-389", "name-821");
        try {
            item.moveTo(ApprovalChainPolicyStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainPolicyStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ApprovalChainPolicy item = ApprovalChainPolicies.newApprovalChainPolicy("code-389", "name-821");
        item.setStatus(ApprovalChainPolicyStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainPolicyStatus.PLANNED), "move");
    }
}
