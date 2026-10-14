package com.acme.finance.spendctl.vendorspend.spendmilestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalVendorSpendMilestoneCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        RegionalVendorSpendMilestoneCapacityRangeRule rule = new RegionalVendorSpendMilestoneCapacityRangeRule(32, 86400);
        RegionalVendorSpendMilestone item = RegionalVendorSpendMilestones.newRegionalVendorSpendMilestone("x", "y");
        item.setCapacity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
