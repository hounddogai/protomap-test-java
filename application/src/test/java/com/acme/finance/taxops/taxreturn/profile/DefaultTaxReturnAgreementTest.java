package com.acme.finance.taxops.taxreturn.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultTaxReturnAgreementTest {
    @Test
    void startsInOpen() {
        DefaultTaxReturnAgreement item = DefaultTaxReturnAgreements.newDefaultTaxReturnAgreement("code-456", "name-946");
        assertEquals(DefaultTaxReturnAgreementStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        DefaultTaxReturnAgreement item = DefaultTaxReturnAgreements.newDefaultTaxReturnAgreement("code-456", "name-946");
        try {
            item.moveTo(DefaultTaxReturnAgreementStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultTaxReturnAgreementStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        DefaultTaxReturnAgreement item = DefaultTaxReturnAgreements.newDefaultTaxReturnAgreement("code-456", "name-946");
        item.setStatus(DefaultTaxReturnAgreementStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultTaxReturnAgreementStatus.OPEN), "move");
    }
}
