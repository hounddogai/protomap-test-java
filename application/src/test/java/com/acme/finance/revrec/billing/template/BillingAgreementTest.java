package com.acme.finance.revrec.billing.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingAgreementTest {
    @Test
    void startsInProposed() {
        BillingAgreement item = BillingAgreements.newBillingAgreement("code-48", "name-363");
        assertEquals(BillingAgreementStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        BillingAgreement item = BillingAgreements.newBillingAgreement("code-48", "name-363");
        try {
            item.moveTo(BillingAgreementStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BillingAgreementStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        BillingAgreement item = BillingAgreements.newBillingAgreement("code-48", "name-363");
        item.setStatus(BillingAgreementStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(BillingAgreementStatus.PROPOSED), "move");
    }
}
