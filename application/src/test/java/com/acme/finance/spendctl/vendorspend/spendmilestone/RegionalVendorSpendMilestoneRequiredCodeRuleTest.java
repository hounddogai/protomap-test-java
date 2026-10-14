package com.acme.finance.spendctl.vendorspend.spendmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalVendorSpendMilestoneRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RegionalVendorSpendMilestoneRequiredCodeRule rule = new RegionalVendorSpendMilestoneRequiredCodeRule("regional vendor spend milestone needs an entry");
        RegionalVendorSpendMilestone item = RegionalVendorSpendMilestones.newRegionalVendorSpendMilestone("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
