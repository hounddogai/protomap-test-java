package com.acme.finance.regreport.validation.validationrequest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalValidationVarianceTest {
    @Test
    void startsInRequested() {
        RegionalValidationVariance item = RegionalValidationVariances.newRegionalValidationVariance("code-531", "name-457");
        assertEquals(RegionalValidationVarianceStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        RegionalValidationVariance item = RegionalValidationVariances.newRegionalValidationVariance("code-531", "name-457");
        try {
            item.moveTo(RegionalValidationVarianceStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalValidationVarianceStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RegionalValidationVariance item = RegionalValidationVariances.newRegionalValidationVariance("code-531", "name-457");
        item.setStatus(RegionalValidationVarianceStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalValidationVarianceStatus.REQUESTED), "move");
    }
}
