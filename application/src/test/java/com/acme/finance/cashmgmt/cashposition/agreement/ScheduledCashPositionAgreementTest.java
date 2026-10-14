package com.acme.finance.cashmgmt.cashposition.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledCashPositionAgreementTest {
    @Test
    void startsInProposed() {
        ScheduledCashPositionAgreement item = ScheduledCashPositionAgreements.newScheduledCashPositionAgreement("code-206", "name-850");
        assertEquals(ScheduledCashPositionAgreementStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ScheduledCashPositionAgreement item = ScheduledCashPositionAgreements.newScheduledCashPositionAgreement("code-206", "name-850");
        try {
            item.moveTo(ScheduledCashPositionAgreementStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledCashPositionAgreementStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ScheduledCashPositionAgreement item = ScheduledCashPositionAgreements.newScheduledCashPositionAgreement("code-206", "name-850");
        item.setStatus(ScheduledCashPositionAgreementStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledCashPositionAgreementStatus.PROPOSED), "move");
    }
}
