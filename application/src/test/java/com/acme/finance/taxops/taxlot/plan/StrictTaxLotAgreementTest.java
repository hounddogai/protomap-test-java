package com.acme.finance.taxops.taxlot.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictTaxLotAgreementTest {
    @Test
    void startsInOpen() {
        StrictTaxLotAgreement item = StrictTaxLotAgreements.newStrictTaxLotAgreement("code-857", "title-917");
        assertEquals(StrictTaxLotAgreementStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        StrictTaxLotAgreement item = StrictTaxLotAgreements.newStrictTaxLotAgreement("code-857", "title-917");
        try {
            item.moveTo(StrictTaxLotAgreementStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictTaxLotAgreementStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        StrictTaxLotAgreement item = StrictTaxLotAgreements.newStrictTaxLotAgreement("code-857", "title-917");
        item.setStatus(StrictTaxLotAgreementStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictTaxLotAgreementStatus.OPEN), "move");
    }
}
