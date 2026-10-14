package com.acme.finance.spendctl.policybreach.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachSummaryTest {
    @Test
    void startsInDraft() {
        PolicyBreachSummary item = PolicyBreachSummaries.newPolicyBreachSummary("code-672", "title-921");
        assertEquals(PolicyBreachSummaryStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        PolicyBreachSummary item = PolicyBreachSummaries.newPolicyBreachSummary("code-672", "title-921");
        try {
            item.moveTo(PolicyBreachSummaryStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PolicyBreachSummaryStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PolicyBreachSummary item = PolicyBreachSummaries.newPolicyBreachSummary("code-672", "title-921");
        item.setStatus(PolicyBreachSummaryStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PolicyBreachSummaryStatus.DRAFT), "move");
    }
}
