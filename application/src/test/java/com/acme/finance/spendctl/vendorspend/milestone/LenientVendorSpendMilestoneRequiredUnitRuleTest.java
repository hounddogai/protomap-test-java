package com.acme.finance.spendctl.vendorspend.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientVendorSpendMilestoneRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        LenientVendorSpendMilestoneRequiredUnitRule rule = new LenientVendorSpendMilestoneRequiredUnitRule("lenient vendor spend milestone needs a value");
        LenientVendorSpendMilestone item = LenientVendorSpendMilestones.newLenientVendorSpendMilestone("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
