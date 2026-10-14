package com.acme.finance.revrec.schedule.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleTierRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        ScheduleTierRequiredCostCenterRule rule = new ScheduleTierRequiredCostCenterRule("schedule tier needs this field");
        ScheduleTier item = ScheduleTiers.newScheduleTier("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
