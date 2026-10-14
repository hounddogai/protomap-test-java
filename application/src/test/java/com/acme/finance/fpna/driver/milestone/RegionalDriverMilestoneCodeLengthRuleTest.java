package com.acme.finance.fpna.driver.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalDriverMilestoneCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RegionalDriverMilestoneCodeLengthRule rule = new RegionalDriverMilestoneCodeLengthRule(16);
        RegionalDriverMilestone item = RegionalDriverMilestones.newRegionalDriverMilestone("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
