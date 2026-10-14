package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultVendorSpendPlanRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DefaultVendorSpendPlanRequiredCodeRule rule = new DefaultVendorSpendPlanRequiredCodeRule("default vendor spend plan needs an entry");
        DefaultVendorSpendPlan item = DefaultVendorSpendPlans.newDefaultVendorSpendPlan("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
