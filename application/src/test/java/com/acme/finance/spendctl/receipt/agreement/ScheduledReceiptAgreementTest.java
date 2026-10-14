package com.acme.finance.spendctl.receipt.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledReceiptAgreementTest {
    @Test
    void startsInIdle() {
        ScheduledReceiptAgreement item = ScheduledReceiptAgreements.newScheduledReceiptAgreement("code-975", "name-143");
        assertEquals(ScheduledReceiptAgreementStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        ScheduledReceiptAgreement item = ScheduledReceiptAgreements.newScheduledReceiptAgreement("code-975", "name-143");
        try {
            item.moveTo(ScheduledReceiptAgreementStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledReceiptAgreementStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ScheduledReceiptAgreement item = ScheduledReceiptAgreements.newScheduledReceiptAgreement("code-975", "name-143");
        item.setStatus(ScheduledReceiptAgreementStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledReceiptAgreementStatus.IDLE), "move");
    }
}
