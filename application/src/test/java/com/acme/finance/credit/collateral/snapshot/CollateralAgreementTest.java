package com.acme.finance.credit.collateral.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralAgreementTest {
    @Test
    void startsInCreated() {
        CollateralAgreement item = CollateralAgreements.newCollateralAgreement("code-595", "name-803");
        assertEquals(CollateralAgreementStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        CollateralAgreement item = CollateralAgreements.newCollateralAgreement("code-595", "name-803");
        try {
            item.moveTo(CollateralAgreementStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CollateralAgreementStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        CollateralAgreement item = CollateralAgreements.newCollateralAgreement("code-595", "name-803");
        item.setStatus(CollateralAgreementStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CollateralAgreementStatus.CREATED), "move");
    }
}
