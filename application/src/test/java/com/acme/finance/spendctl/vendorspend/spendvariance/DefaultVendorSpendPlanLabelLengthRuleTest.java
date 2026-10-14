package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultVendorSpendPlanLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        DefaultVendorSpendPlanLabelLengthRule rule = new DefaultVendorSpendPlanLabelLengthRule(16);
        DefaultVendorSpendPlan item = DefaultVendorSpendPlans.newDefaultVendorSpendPlan("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
