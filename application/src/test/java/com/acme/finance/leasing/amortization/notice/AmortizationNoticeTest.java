package com.acme.finance.leasing.amortization.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationNoticeTest {
    @Test
    void startsInNew() {
        AmortizationNotice item = AmortizationNotices.newAmortizationNotice("code-332", "label-923");
        assertEquals(AmortizationNoticeStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        AmortizationNotice item = AmortizationNotices.newAmortizationNotice("code-332", "label-923");
        try {
            item.moveTo(AmortizationNoticeStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AmortizationNoticeStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        AmortizationNotice item = AmortizationNotices.newAmortizationNotice("code-332", "label-923");
        item.setStatus(AmortizationNoticeStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AmortizationNoticeStatus.NEW), "move");
    }
}
