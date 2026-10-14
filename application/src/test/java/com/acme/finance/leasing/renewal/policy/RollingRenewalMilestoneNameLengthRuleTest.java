package com.acme.finance.leasing.renewal.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingRenewalMilestoneNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RollingRenewalMilestoneNameLengthRule rule = new RollingRenewalMilestoneNameLengthRule(120);
        RollingRenewalMilestone item = RollingRenewalMilestones.newRollingRenewalMilestone("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
