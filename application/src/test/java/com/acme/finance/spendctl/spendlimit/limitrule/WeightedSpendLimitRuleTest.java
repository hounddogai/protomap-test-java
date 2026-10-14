package com.acme.finance.spendctl.spendlimit.limitrule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedSpendLimitRuleTest {
    @Test
    void startsInProposed() {
        WeightedSpendLimitRule item = WeightedSpendLimitRules.newWeightedSpendLimitRule("code-298", "label-316");
        assertEquals(WeightedSpendLimitRuleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        WeightedSpendLimitRule item = WeightedSpendLimitRules.newWeightedSpendLimitRule("code-298", "label-316");
        try {
            item.moveTo(WeightedSpendLimitRuleStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedSpendLimitRuleStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        WeightedSpendLimitRule item = WeightedSpendLimitRules.newWeightedSpendLimitRule("code-298", "label-316");
        item.setStatus(WeightedSpendLimitRuleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedSpendLimitRuleStatus.PROPOSED), "move");
    }
}
