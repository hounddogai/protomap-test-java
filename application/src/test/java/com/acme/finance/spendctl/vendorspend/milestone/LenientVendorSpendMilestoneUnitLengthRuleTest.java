package com.acme.finance.spendctl.vendorspend.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientVendorSpendMilestoneUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        LenientVendorSpendMilestoneUnitLengthRule rule = new LenientVendorSpendMilestoneUnitLengthRule(120);
        LenientVendorSpendMilestone item = LenientVendorSpendMilestones.newLenientVendorSpendMilestone("x", "y");
        item.setUnit("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
