package com.acme.finance.cashmgmt.sweep.sweepnotice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepAgreementTest {
    @Test
    void startsInIdle() {
        SweepAgreement item = SweepAgreements.newSweepAgreement("code-971", "label-738");
        assertEquals(SweepAgreementStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        SweepAgreement item = SweepAgreements.newSweepAgreement("code-971", "label-738");
        try {
            item.moveTo(SweepAgreementStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SweepAgreementStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        SweepAgreement item = SweepAgreements.newSweepAgreement("code-971", "label-738");
        item.setStatus(SweepAgreementStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SweepAgreementStatus.IDLE), "move");
    }
}
