package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitRuleTest {
    @Test
    void startsInOpen() {
        SpendLimitRule item = SpendLimitRules.newSpendLimitRule("code-940", "name-495");
        assertEquals(SpendLimitRuleStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        SpendLimitRule item = SpendLimitRules.newSpendLimitRule("code-940", "name-495");
        try {
            item.moveTo(SpendLimitRuleStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SpendLimitRuleStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        SpendLimitRule item = SpendLimitRules.newSpendLimitRule("code-940", "name-495");
        item.setStatus(SpendLimitRuleStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SpendLimitRuleStatus.OPEN), "move");
    }
}
