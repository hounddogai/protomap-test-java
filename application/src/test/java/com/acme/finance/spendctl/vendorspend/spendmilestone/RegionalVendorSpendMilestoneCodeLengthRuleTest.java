package com.acme.finance.spendctl.vendorspend.spendmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalVendorSpendMilestoneCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RegionalVendorSpendMilestoneCodeLengthRule rule = new RegionalVendorSpendMilestoneCodeLengthRule(3600);
        RegionalVendorSpendMilestone item = RegionalVendorSpendMilestones.newRegionalVendorSpendMilestone("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
