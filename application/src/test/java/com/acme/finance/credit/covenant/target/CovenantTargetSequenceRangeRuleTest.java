package com.acme.finance.credit.covenant.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantTargetSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        CovenantTargetSequenceRangeRule rule = new CovenantTargetSequenceRangeRule(16, 64);
        CovenantTarget item = CovenantTargets.newCovenantTarget("x", "y");
        item.setSequence(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
