package com.acme.finance.spendctl.vendorspend.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryVendorSpendMilestoneRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        PrimaryVendorSpendMilestoneRequiredTimezoneRule rule = new PrimaryVendorSpendMilestoneRequiredTimezoneRule("primary vendor spend milestone needs a value");
        PrimaryVendorSpendMilestone item = PrimaryVendorSpendMilestones.newPrimaryVendorSpendMilestone("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
