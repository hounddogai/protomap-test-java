package com.acme.finance.credit.covenant.covenantrecord;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantAdjustmentMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        CovenantAdjustmentMaximumRangeRule rule = new CovenantAdjustmentMaximumRangeRule(9.1, 3437.3);
        CovenantAdjustment item = CovenantAdjustments.newCovenantAdjustment("x", "y");
        item.setMaximum(3438.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
