package com.acme.finance.spendctl.receipt.receiptagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualReceiptAgreementTest {
    @Test
    void startsInIdle() {
        ManualReceiptAgreement item = ManualReceiptAgreements.newManualReceiptAgreement("code-505", "label-870");
        assertEquals(ManualReceiptAgreementStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        ManualReceiptAgreement item = ManualReceiptAgreements.newManualReceiptAgreement("code-505", "label-870");
        try {
            item.moveTo(ManualReceiptAgreementStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualReceiptAgreementStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ManualReceiptAgreement item = ManualReceiptAgreements.newManualReceiptAgreement("code-505", "label-870");
        item.setStatus(ManualReceiptAgreementStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualReceiptAgreementStatus.IDLE), "move");
    }
}
