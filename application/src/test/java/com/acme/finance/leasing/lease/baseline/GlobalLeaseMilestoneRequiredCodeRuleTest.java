package com.acme.finance.leasing.lease.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalLeaseMilestoneRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalLeaseMilestoneRequiredCodeRule rule = new GlobalLeaseMilestoneRequiredCodeRule("global lease milestone needs a value");
        GlobalLeaseMilestone item = GlobalLeaseMilestones.newGlobalLeaseMilestone("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
