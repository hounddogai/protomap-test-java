package com.acme.finance.closeops.consolidation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryConsolidationAgreementTest {
    @Test
    void startsInProposed() {
        PrimaryConsolidationAgreement item = PrimaryConsolidationAgreements.newPrimaryConsolidationAgreement("code-811", "title-164");
        assertEquals(PrimaryConsolidationAgreementStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        PrimaryConsolidationAgreement item = PrimaryConsolidationAgreements.newPrimaryConsolidationAgreement("code-811", "title-164");
        try {
            item.moveTo(PrimaryConsolidationAgreementStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryConsolidationAgreementStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PrimaryConsolidationAgreement item = PrimaryConsolidationAgreements.newPrimaryConsolidationAgreement("code-811", "title-164");
        item.setStatus(PrimaryConsolidationAgreementStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryConsolidationAgreementStatus.PROPOSED), "move");
    }
}
