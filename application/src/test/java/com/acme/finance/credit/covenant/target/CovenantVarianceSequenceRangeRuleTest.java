package com.acme.finance.credit.covenant.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantVarianceSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        CovenantVarianceSequenceRangeRule rule = new CovenantVarianceSequenceRangeRule(64, 1000);
        CovenantVariance item = CovenantVariances.newCovenantVariance("x", "y");
        item.setSequence(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
