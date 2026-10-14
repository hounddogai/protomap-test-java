package com.acme.finance.spendctl.receipt.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptAgreementTest {
    @Test
    void startsInNew() {
        ReceiptAgreement item = ReceiptAgreements.newReceiptAgreement("code-39", "title-940");
        assertEquals(ReceiptAgreementStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        ReceiptAgreement item = ReceiptAgreements.newReceiptAgreement("code-39", "title-940");
        try {
            item.moveTo(ReceiptAgreementStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReceiptAgreementStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ReceiptAgreement item = ReceiptAgreements.newReceiptAgreement("code-39", "title-940");
        item.setStatus(ReceiptAgreementStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReceiptAgreementStatus.NEW), "move");
    }
}
