package com.acme.finance.leasing.renewal.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingRenewalMilestoneRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RollingRenewalMilestoneRequiredNameRule rule = new RollingRenewalMilestoneRequiredNameRule("rolling renewal milestone needs a value");
        RollingRenewalMilestone item = RollingRenewalMilestones.newRollingRenewalMilestone("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
