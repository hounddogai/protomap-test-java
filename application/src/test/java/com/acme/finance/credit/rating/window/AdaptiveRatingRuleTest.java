package com.acme.finance.credit.rating.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveRatingRuleTest {
    @Test
    void startsInRequested() {
        AdaptiveRatingRule item = AdaptiveRatingRules.newAdaptiveRatingRule("code-953", "label-92");
        assertEquals(AdaptiveRatingRuleStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        AdaptiveRatingRule item = AdaptiveRatingRules.newAdaptiveRatingRule("code-953", "label-92");
        try {
            item.moveTo(AdaptiveRatingRuleStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveRatingRuleStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        AdaptiveRatingRule item = AdaptiveRatingRules.newAdaptiveRatingRule("code-953", "label-92");
        item.setStatus(AdaptiveRatingRuleStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveRatingRuleStatus.REQUESTED), "move");
    }
}
