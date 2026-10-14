package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultVendorSpendPlanCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        DefaultVendorSpendPlanCostRangeRule rule = new DefaultVendorSpendPlanCostRangeRule(7.7, 117.5);
        DefaultVendorSpendPlan item = DefaultVendorSpendPlans.newDefaultVendorSpendPlan("x", "y");
        item.setCost(119.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
