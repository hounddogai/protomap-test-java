package com.acme.finance.fpna.headcountplan.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanAgreementTest {
    @Test
    void startsInPlanned() {
        HeadcountPlanAgreement item = HeadcountPlanAgreements.newHeadcountPlanAgreement("code-269", "name-424");
        assertEquals(HeadcountPlanAgreementStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        HeadcountPlanAgreement item = HeadcountPlanAgreements.newHeadcountPlanAgreement("code-269", "name-424");
        try {
            item.moveTo(HeadcountPlanAgreementStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(HeadcountPlanAgreementStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        HeadcountPlanAgreement item = HeadcountPlanAgreements.newHeadcountPlanAgreement("code-269", "name-424");
        item.setStatus(HeadcountPlanAgreementStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(HeadcountPlanAgreementStatus.PLANNED), "move");
    }
}
