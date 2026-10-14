package com.acme.finance.taxops.taxlot.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotAgreementTest {
    @Test
    void startsInRequested() {
        TaxLotAgreement item = TaxLotAgreements.newTaxLotAgreement("code-450", "label-620");
        assertEquals(TaxLotAgreementStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        TaxLotAgreement item = TaxLotAgreements.newTaxLotAgreement("code-450", "label-620");
        try {
            item.moveTo(TaxLotAgreementStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxLotAgreementStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        TaxLotAgreement item = TaxLotAgreements.newTaxLotAgreement("code-450", "label-620");
        item.setStatus(TaxLotAgreementStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxLotAgreementStatus.REQUESTED), "move");
    }
}
