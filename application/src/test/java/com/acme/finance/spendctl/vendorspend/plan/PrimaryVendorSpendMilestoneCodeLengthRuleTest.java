package com.acme.finance.spendctl.vendorspend.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryVendorSpendMilestoneCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PrimaryVendorSpendMilestoneCodeLengthRule rule = new PrimaryVendorSpendMilestoneCodeLengthRule(64);
        PrimaryVendorSpendMilestone item = PrimaryVendorSpendMilestones.newPrimaryVendorSpendMilestone("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
