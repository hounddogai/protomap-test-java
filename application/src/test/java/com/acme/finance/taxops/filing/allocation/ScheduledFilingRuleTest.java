package com.acme.finance.taxops.filing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledFilingRuleTest {
    @Test
    void startsInOpen() {
        ScheduledFilingRule item = ScheduledFilingRules.newScheduledFilingRule("code-130", "title-493");
        assertEquals(ScheduledFilingRuleStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        ScheduledFilingRule item = ScheduledFilingRules.newScheduledFilingRule("code-130", "title-493");
        try {
            item.moveTo(ScheduledFilingRuleStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledFilingRuleStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ScheduledFilingRule item = ScheduledFilingRules.newScheduledFilingRule("code-130", "title-493");
        item.setStatus(ScheduledFilingRuleStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledFilingRuleStatus.OPEN), "move");
    }
}
