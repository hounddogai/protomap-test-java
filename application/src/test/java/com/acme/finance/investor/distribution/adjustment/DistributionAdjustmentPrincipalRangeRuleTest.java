package com.acme.finance.investor.distribution.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionAdjustmentPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        DistributionAdjustmentPrincipalRangeRule rule = new DistributionAdjustmentPrincipalRangeRule(3.2, 1736.6);
        DistributionAdjustment item = DistributionAdjustments.newDistributionAdjustment("x", "y");
        item.setPrincipal(1738.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
