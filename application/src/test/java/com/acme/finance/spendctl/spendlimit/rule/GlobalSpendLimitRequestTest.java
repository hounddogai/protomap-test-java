package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalSpendLimitRequestTest {
    @Test
    void startsInIdle() {
        GlobalSpendLimitRequest item = GlobalSpendLimitRequests.newGlobalSpendLimitRequest("code-834", "name-519");
        assertEquals(GlobalSpendLimitRequestStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        GlobalSpendLimitRequest item = GlobalSpendLimitRequests.newGlobalSpendLimitRequest("code-834", "name-519");
        try {
            item.moveTo(GlobalSpendLimitRequestStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalSpendLimitRequestStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        GlobalSpendLimitRequest item = GlobalSpendLimitRequests.newGlobalSpendLimitRequest("code-834", "name-519");
        item.setStatus(GlobalSpendLimitRequestStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalSpendLimitRequestStatus.IDLE), "move");
    }
}
