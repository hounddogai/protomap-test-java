package com.acme.finance.spendctl.policybreach.breachwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyPolicyBreachSummaryTest {
    @Test
    void startsInOpen() {
        LegacyPolicyBreachSummary item = LegacyPolicyBreachSummaries.newLegacyPolicyBreachSummary("code-995", "label-279");
        assertEquals(LegacyPolicyBreachSummaryStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        LegacyPolicyBreachSummary item = LegacyPolicyBreachSummaries.newLegacyPolicyBreachSummary("code-995", "label-279");
        try {
            item.moveTo(LegacyPolicyBreachSummaryStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyPolicyBreachSummaryStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        LegacyPolicyBreachSummary item = LegacyPolicyBreachSummaries.newLegacyPolicyBreachSummary("code-995", "label-279");
        item.setStatus(LegacyPolicyBreachSummaryStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyPolicyBreachSummaryStatus.OPEN), "move");
    }
}
