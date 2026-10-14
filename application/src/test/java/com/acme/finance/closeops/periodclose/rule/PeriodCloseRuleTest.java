package com.acme.finance.closeops.periodclose.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseRuleTest {
    @Test
    void startsInCreated() {
        PeriodCloseRule item = PeriodCloseRules.newPeriodCloseRule("code-244", "name-509");
        assertEquals(PeriodCloseRuleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        PeriodCloseRule item = PeriodCloseRules.newPeriodCloseRule("code-244", "name-509");
        try {
            item.moveTo(PeriodCloseRuleStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PeriodCloseRuleStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PeriodCloseRule item = PeriodCloseRules.newPeriodCloseRule("code-244", "name-509");
        item.setStatus(PeriodCloseRuleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PeriodCloseRuleStatus.CREATED), "move");
    }
}
