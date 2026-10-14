package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseAgreementTest {
    @Test
    void startsInIdle() {
        RightOfUseAgreement item = RightOfUseAgreements.newRightOfUseAgreement("code-997", "label-586");
        assertEquals(RightOfUseAgreementStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        RightOfUseAgreement item = RightOfUseAgreements.newRightOfUseAgreement("code-997", "label-586");
        try {
            item.moveTo(RightOfUseAgreementStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RightOfUseAgreementStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RightOfUseAgreement item = RightOfUseAgreements.newRightOfUseAgreement("code-997", "label-586");
        item.setStatus(RightOfUseAgreementStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RightOfUseAgreementStatus.IDLE), "move");
    }
}
