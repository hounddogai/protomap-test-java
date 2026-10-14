package com.acme.finance.credit.limitbreach.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalLimitBreachAgreementTest {
    @Test
    void startsInPlanned() {
        RegionalLimitBreachAgreement item = RegionalLimitBreachAgreements.newRegionalLimitBreachAgreement("code-827", "title-891");
        assertEquals(RegionalLimitBreachAgreementStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        RegionalLimitBreachAgreement item = RegionalLimitBreachAgreements.newRegionalLimitBreachAgreement("code-827", "title-891");
        try {
            item.moveTo(RegionalLimitBreachAgreementStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalLimitBreachAgreementStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        RegionalLimitBreachAgreement item = RegionalLimitBreachAgreements.newRegionalLimitBreachAgreement("code-827", "title-891");
        item.setStatus(RegionalLimitBreachAgreementStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalLimitBreachAgreementStatus.PLANNED), "move");
    }
}
