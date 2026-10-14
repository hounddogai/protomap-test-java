package com.acme.finance.revrec.contract.contractagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingContractAgreementTest {
    @Test
    void startsInCreated() {
        RollingContractAgreement item = RollingContractAgreements.newRollingContractAgreement("code-879", "label-684");
        assertEquals(RollingContractAgreementStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        RollingContractAgreement item = RollingContractAgreements.newRollingContractAgreement("code-879", "label-684");
        try {
            item.moveTo(RollingContractAgreementStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingContractAgreementStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RollingContractAgreement item = RollingContractAgreements.newRollingContractAgreement("code-879", "label-684");
        item.setStatus(RollingContractAgreementStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingContractAgreementStatus.CREATED), "move");
    }
}
