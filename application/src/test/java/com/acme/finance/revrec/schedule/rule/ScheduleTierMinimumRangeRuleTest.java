package com.acme.finance.revrec.schedule.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleTierMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        ScheduleTierMinimumRangeRule rule = new ScheduleTierMinimumRangeRule(8.4, 4015.6);
        ScheduleTier item = ScheduleTiers.newScheduleTier("x", "y");
        item.setMinimum(4017.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
