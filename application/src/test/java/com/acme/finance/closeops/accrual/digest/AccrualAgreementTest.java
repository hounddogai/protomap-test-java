package com.acme.finance.closeops.accrual.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualAgreementTest {
    @Test
    void startsInCreated() {
        AccrualAgreement item = AccrualAgreements.newAccrualAgreement("code-340", "name-119");
        assertEquals(AccrualAgreementStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        AccrualAgreement item = AccrualAgreements.newAccrualAgreement("code-340", "name-119");
        try {
            item.moveTo(AccrualAgreementStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualAgreementStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AccrualAgreement item = AccrualAgreements.newAccrualAgreement("code-340", "name-119");
        item.setStatus(AccrualAgreementStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualAgreementStatus.CREATED), "move");
    }
}
