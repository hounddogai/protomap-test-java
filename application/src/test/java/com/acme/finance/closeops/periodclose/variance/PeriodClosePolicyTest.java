package com.acme.finance.closeops.periodclose.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodClosePolicyTest {
    @Test
    void startsInOpen() {
        PeriodClosePolicy item = PeriodClosePolicies.newPeriodClosePolicy("code-441", "label-61");
        assertEquals(PeriodClosePolicyStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        PeriodClosePolicy item = PeriodClosePolicies.newPeriodClosePolicy("code-441", "label-61");
        try {
            item.moveTo(PeriodClosePolicyStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PeriodClosePolicyStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PeriodClosePolicy item = PeriodClosePolicies.newPeriodClosePolicy("code-441", "label-61");
        item.setStatus(PeriodClosePolicyStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PeriodClosePolicyStatus.OPEN), "move");
    }
}
