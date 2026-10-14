package com.acme.finance.credit.rating.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingRuleTest {
    @Test
    void startsInIdle() {
        RatingRule item = RatingRules.newRatingRule("code-851", "name-875");
        assertEquals(RatingRuleStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        RatingRule item = RatingRules.newRatingRule("code-851", "name-875");
        try {
            item.moveTo(RatingRuleStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RatingRuleStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RatingRule item = RatingRules.newRatingRule("code-851", "name-875");
        item.setStatus(RatingRuleStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RatingRuleStatus.IDLE), "move");
    }
}
