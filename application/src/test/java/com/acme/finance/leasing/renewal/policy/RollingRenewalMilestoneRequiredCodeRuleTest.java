package com.acme.finance.leasing.renewal.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingRenewalMilestoneRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RollingRenewalMilestoneRequiredCodeRule rule = new RollingRenewalMilestoneRequiredCodeRule("rolling renewal milestone needs a value");
        RollingRenewalMilestone item = RollingRenewalMilestones.newRollingRenewalMilestone("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
