package com.acme.finance.regreport.statutoryreturn.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnTargetCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        StatutoryReturnTargetCapacityRangeRule rule = new StatutoryReturnTargetCapacityRangeRule(16, 120);
        StatutoryReturnTarget item = StatutoryReturnTargets.newStatutoryReturnTarget("x", "y");
        item.setCapacity(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
