package com.acme.finance.spendctl.vendorspend.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientVendorSpendMilestoneRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LenientVendorSpendMilestoneRequiredCodeRule rule = new LenientVendorSpendMilestoneRequiredCodeRule("lenient vendor spend milestone needs a value");
        LenientVendorSpendMilestone item = LenientVendorSpendMilestones.newLenientVendorSpendMilestone("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
