package com.acme.finance.leasing.remeasurement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementAgreementTest {
    @Test
    void startsInDraft() {
        RemeasurementAgreement item = RemeasurementAgreements.newRemeasurementAgreement("code-681", "title-65");
        assertEquals(RemeasurementAgreementStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        RemeasurementAgreement item = RemeasurementAgreements.newRemeasurementAgreement("code-681", "title-65");
        try {
            item.moveTo(RemeasurementAgreementStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RemeasurementAgreementStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RemeasurementAgreement item = RemeasurementAgreements.newRemeasurementAgreement("code-681", "title-65");
        item.setStatus(RemeasurementAgreementStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RemeasurementAgreementStatus.DRAFT), "move");
    }
}
