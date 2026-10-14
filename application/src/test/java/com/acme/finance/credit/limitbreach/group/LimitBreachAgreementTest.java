package com.acme.finance.credit.limitbreach.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachAgreementTest {
    @Test
    void startsInPlanned() {
        LimitBreachAgreement item = LimitBreachAgreements.newLimitBreachAgreement("code-629", "name-336");
        assertEquals(LimitBreachAgreementStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        LimitBreachAgreement item = LimitBreachAgreements.newLimitBreachAgreement("code-629", "name-336");
        try {
            item.moveTo(LimitBreachAgreementStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LimitBreachAgreementStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        LimitBreachAgreement item = LimitBreachAgreements.newLimitBreachAgreement("code-629", "name-336");
        item.setStatus(LimitBreachAgreementStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LimitBreachAgreementStatus.PLANNED), "move");
    }
}
