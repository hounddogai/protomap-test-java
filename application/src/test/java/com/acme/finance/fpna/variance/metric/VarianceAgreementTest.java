package com.acme.finance.fpna.variance.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceAgreementTest {
    @Test
    void startsInOpen() {
        VarianceAgreement item = VarianceAgreements.newVarianceAgreement("code-411", "name-557");
        assertEquals(VarianceAgreementStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        VarianceAgreement item = VarianceAgreements.newVarianceAgreement("code-411", "name-557");
        try {
            item.moveTo(VarianceAgreementStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VarianceAgreementStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        VarianceAgreement item = VarianceAgreements.newVarianceAgreement("code-411", "name-557");
        item.setStatus(VarianceAgreementStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VarianceAgreementStatus.OPEN), "move");
    }
}
