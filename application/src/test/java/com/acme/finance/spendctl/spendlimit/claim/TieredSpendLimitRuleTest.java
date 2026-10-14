package com.acme.finance.spendctl.spendlimit.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredSpendLimitRuleTest {
    @Test
    void startsInPlanned() {
        TieredSpendLimitRule item = TieredSpendLimitRules.newTieredSpendLimitRule("code-11", "name-654");
        assertEquals(TieredSpendLimitRuleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        TieredSpendLimitRule item = TieredSpendLimitRules.newTieredSpendLimitRule("code-11", "name-654");
        try {
            item.moveTo(TieredSpendLimitRuleStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredSpendLimitRuleStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        TieredSpendLimitRule item = TieredSpendLimitRules.newTieredSpendLimitRule("code-11", "name-654");
        item.setStatus(TieredSpendLimitRuleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredSpendLimitRuleStatus.PLANNED), "move");
    }
}
