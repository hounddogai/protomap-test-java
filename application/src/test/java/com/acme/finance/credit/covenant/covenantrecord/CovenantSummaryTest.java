package com.acme.finance.credit.covenant.covenantrecord;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantSummaryTest {
    @Test
    void startsInIdle() {
        CovenantSummary item = CovenantSummaries.newCovenantSummary("code-988", "title-251");
        assertEquals(CovenantSummaryStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        CovenantSummary item = CovenantSummaries.newCovenantSummary("code-988", "title-251");
        try {
            item.moveTo(CovenantSummaryStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CovenantSummaryStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        CovenantSummary item = CovenantSummaries.newCovenantSummary("code-988", "title-251");
        item.setStatus(CovenantSummaryStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CovenantSummaryStatus.IDLE), "move");
    }
}
