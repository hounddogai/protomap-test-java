package com.acme.finance.credit.limitbreach.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachNoticeTest {
    @Test
    void startsInIdle() {
        LimitBreachNotice item = LimitBreachNotices.newLimitBreachNotice("code-380", "label-214");
        assertEquals(LimitBreachNoticeStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        LimitBreachNotice item = LimitBreachNotices.newLimitBreachNotice("code-380", "label-214");
        try {
            item.moveTo(LimitBreachNoticeStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LimitBreachNoticeStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        LimitBreachNotice item = LimitBreachNotices.newLimitBreachNotice("code-380", "label-214");
        item.setStatus(LimitBreachNoticeStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LimitBreachNoticeStatus.IDLE), "move");
    }
}
