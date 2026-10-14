package com.acme.finance.revrec.schedule.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedSchedulePlanRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        WeightedSchedulePlanRequiredChecksumRule rule = new WeightedSchedulePlanRequiredChecksumRule("weighted schedule plan needs an entry");
        WeightedSchedulePlan item = WeightedSchedulePlans.newWeightedSchedulePlan("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
