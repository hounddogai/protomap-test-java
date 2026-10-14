package com.acme.finance.taxops.provision.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionAgreementTest {
    @Test
    void startsInCreated() {
        ProvisionAgreement item = ProvisionAgreements.newProvisionAgreement("code-511", "name-777");
        assertEquals(ProvisionAgreementStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        ProvisionAgreement item = ProvisionAgreements.newProvisionAgreement("code-511", "name-777");
        try {
            item.moveTo(ProvisionAgreementStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ProvisionAgreementStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ProvisionAgreement item = ProvisionAgreements.newProvisionAgreement("code-511", "name-777");
        item.setStatus(ProvisionAgreementStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ProvisionAgreementStatus.CREATED), "move");
    }
}
