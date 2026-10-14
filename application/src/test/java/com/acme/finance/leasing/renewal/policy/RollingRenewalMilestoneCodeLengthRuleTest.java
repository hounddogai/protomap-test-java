package com.acme.finance.leasing.renewal.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingRenewalMilestoneCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RollingRenewalMilestoneCodeLengthRule rule = new RollingRenewalMilestoneCodeLengthRule(64);
        RollingRenewalMilestone item = RollingRenewalMilestones.newRollingRenewalMilestone("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
