package com.acme.finance.fpna.planversion.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionAgreementTest {
    @Test
    void startsInCreated() {
        PlanVersionAgreement item = PlanVersionAgreements.newPlanVersionAgreement("code-552", "title-986");
        assertEquals(PlanVersionAgreementStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        PlanVersionAgreement item = PlanVersionAgreements.newPlanVersionAgreement("code-552", "title-986");
        try {
            item.moveTo(PlanVersionAgreementStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PlanVersionAgreementStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PlanVersionAgreement item = PlanVersionAgreements.newPlanVersionAgreement("code-552", "title-986");
        item.setStatus(PlanVersionAgreementStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PlanVersionAgreementStatus.CREATED), "move");
    }
}
