package com.acme.finance.spendctl.vendorspend.spendmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalVendorSpendMilestoneRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RegionalVendorSpendMilestoneRequiredNameRule rule = new RegionalVendorSpendMilestoneRequiredNameRule("regional vendor spend milestone needs a value");
        RegionalVendorSpendMilestone item = RegionalVendorSpendMilestones.newRegionalVendorSpendMilestone("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
