package com.acme.finance.investor.fund.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundScoreTest {
    @Test
    void startsInPlanned() {
        FundScore item = FundScores.newFundScore("code-431", "title-988");
        assertEquals(FundScoreStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        FundScore item = FundScores.newFundScore("code-431", "title-988");
        try {
            item.moveTo(FundScoreStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FundScoreStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        FundScore item = FundScores.newFundScore("code-431", "title-988");
        item.setStatus(FundScoreStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FundScoreStatus.PLANNED), "move");
    }
}
