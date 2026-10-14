package com.acme.finance.fpna.variance.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalVarianceAgreementTest {
    @Test
    void startsInDraft() {
        RegionalVarianceAgreement item = RegionalVarianceAgreements.newRegionalVarianceAgreement("code-13", "title-46");
        assertEquals(RegionalVarianceAgreementStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        RegionalVarianceAgreement item = RegionalVarianceAgreements.newRegionalVarianceAgreement("code-13", "title-46");
        try {
            item.moveTo(RegionalVarianceAgreementStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalVarianceAgreementStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RegionalVarianceAgreement item = RegionalVarianceAgreements.newRegionalVarianceAgreement("code-13", "title-46");
        item.setStatus(RegionalVarianceAgreementStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalVarianceAgreementStatus.DRAFT), "move");
    }
}
