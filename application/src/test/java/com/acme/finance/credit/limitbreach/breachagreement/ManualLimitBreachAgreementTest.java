package com.acme.finance.credit.limitbreach.breachagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualLimitBreachAgreementTest {
    @Test
    void startsInCreated() {
        ManualLimitBreachAgreement item = ManualLimitBreachAgreements.newManualLimitBreachAgreement("code-833", "label-582");
        assertEquals(ManualLimitBreachAgreementStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        ManualLimitBreachAgreement item = ManualLimitBreachAgreements.newManualLimitBreachAgreement("code-833", "label-582");
        try {
            item.moveTo(ManualLimitBreachAgreementStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualLimitBreachAgreementStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ManualLimitBreachAgreement item = ManualLimitBreachAgreements.newManualLimitBreachAgreement("code-833", "label-582");
        item.setStatus(ManualLimitBreachAgreementStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualLimitBreachAgreementStatus.CREATED), "move");
    }
}
