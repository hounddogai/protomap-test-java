package com.acme.finance.spendctl.vendorspend.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryVendorSpendMilestoneTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        PrimaryVendorSpendMilestoneTimezoneLengthRule rule = new PrimaryVendorSpendMilestoneTimezoneLengthRule(255);
        PrimaryVendorSpendMilestone item = PrimaryVendorSpendMilestones.newPrimaryVendorSpendMilestone("x", "y");
        item.setTimezone("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
