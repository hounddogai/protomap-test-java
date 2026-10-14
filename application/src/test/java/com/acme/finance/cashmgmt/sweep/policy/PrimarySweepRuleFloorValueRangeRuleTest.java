package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimarySweepRuleFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        PrimarySweepRuleFloorValueRangeRule rule = new PrimarySweepRuleFloorValueRangeRule(6.8, 4444.8);
        PrimarySweepRule item = PrimarySweepRules.newPrimarySweepRule("x", "y");
        item.setFloorValue(4446.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
