package com.acme.finance.credit.creditline.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLinePlanTest {
    @Test
    void startsInDraft() {
        CreditLinePlan item = CreditLinePlans.newCreditLinePlan("code-752", "title-308");
        assertEquals(CreditLinePlanStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        CreditLinePlan item = CreditLinePlans.newCreditLinePlan("code-752", "title-308");
        try {
            item.moveTo(CreditLinePlanStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CreditLinePlanStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        CreditLinePlan item = CreditLinePlans.newCreditLinePlan("code-752", "title-308");
        item.setStatus(CreditLinePlanStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CreditLinePlanStatus.DRAFT), "move");
    }
}
