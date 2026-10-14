package com.acme.finance.spendctl.approvalchain.chainprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainAgreementTest {
    @Test
    void startsInDraft() {
        ApprovalChainAgreement item = ApprovalChainAgreements.newApprovalChainAgreement("code-751", "name-234");
        assertEquals(ApprovalChainAgreementStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        ApprovalChainAgreement item = ApprovalChainAgreements.newApprovalChainAgreement("code-751", "name-234");
        try {
            item.moveTo(ApprovalChainAgreementStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainAgreementStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ApprovalChainAgreement item = ApprovalChainAgreements.newApprovalChainAgreement("code-751", "name-234");
        item.setStatus(ApprovalChainAgreementStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainAgreementStatus.DRAFT), "move");
    }
}
