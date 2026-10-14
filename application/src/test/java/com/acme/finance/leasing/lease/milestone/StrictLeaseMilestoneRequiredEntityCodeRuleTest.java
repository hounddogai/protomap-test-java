package com.acme.finance.leasing.lease.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictLeaseMilestoneRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        StrictLeaseMilestoneRequiredEntityCodeRule rule = new StrictLeaseMilestoneRequiredEntityCodeRule("strict lease milestone needs this field");
        StrictLeaseMilestone item = StrictLeaseMilestones.newStrictLeaseMilestone("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
