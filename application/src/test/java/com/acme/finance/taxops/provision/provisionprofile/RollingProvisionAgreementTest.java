package com.acme.finance.taxops.provision.provisionprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingProvisionAgreementTest {
    @Test
    void startsInProposed() {
        RollingProvisionAgreement item = RollingProvisionAgreements.newRollingProvisionAgreement("code-883", "name-690");
        assertEquals(RollingProvisionAgreementStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        RollingProvisionAgreement item = RollingProvisionAgreements.newRollingProvisionAgreement("code-883", "name-690");
        try {
            item.moveTo(RollingProvisionAgreementStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingProvisionAgreementStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RollingProvisionAgreement item = RollingProvisionAgreements.newRollingProvisionAgreement("code-883", "name-690");
        item.setStatus(RollingProvisionAgreementStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingProvisionAgreementStatus.PROPOSED), "move");
    }
}
