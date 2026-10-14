package com.acme.finance.closeops.elimination.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingEliminationExceptionPriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        PendingEliminationExceptionPriorityRangeRule rule = new PendingEliminationExceptionPriorityRangeRule(32, 80);
        PendingEliminationException item = PendingEliminationExceptions.newPendingEliminationException("x", "y");
        item.setPriority(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
