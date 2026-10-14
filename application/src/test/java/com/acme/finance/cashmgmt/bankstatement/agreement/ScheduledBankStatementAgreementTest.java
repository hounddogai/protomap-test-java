package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledBankStatementAgreementTest {
    @Test
    void startsInProposed() {
        ScheduledBankStatementAgreement item = ScheduledBankStatementAgreements.newScheduledBankStatementAgreement("code-165", "label-52");
        assertEquals(ScheduledBankStatementAgreementStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ScheduledBankStatementAgreement item = ScheduledBankStatementAgreements.newScheduledBankStatementAgreement("code-165", "label-52");
        try {
            item.moveTo(ScheduledBankStatementAgreementStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledBankStatementAgreementStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ScheduledBankStatementAgreement item = ScheduledBankStatementAgreements.newScheduledBankStatementAgreement("code-165", "label-52");
        item.setStatus(ScheduledBankStatementAgreementStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledBankStatementAgreementStatus.PROPOSED), "move");
    }
}
