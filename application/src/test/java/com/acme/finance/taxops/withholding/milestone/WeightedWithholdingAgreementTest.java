package com.acme.finance.taxops.withholding.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedWithholdingAgreementTest {
    @Test
    void startsInPlanned() {
        WeightedWithholdingAgreement item = WeightedWithholdingAgreements.newWeightedWithholdingAgreement("code-14", "label-662");
        assertEquals(WeightedWithholdingAgreementStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        WeightedWithholdingAgreement item = WeightedWithholdingAgreements.newWeightedWithholdingAgreement("code-14", "label-662");
        try {
            item.moveTo(WeightedWithholdingAgreementStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedWithholdingAgreementStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        WeightedWithholdingAgreement item = WeightedWithholdingAgreements.newWeightedWithholdingAgreement("code-14", "label-662");
        item.setStatus(WeightedWithholdingAgreementStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedWithholdingAgreementStatus.PLANNED), "move");
    }
}
