package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingVendorSpendVarianceMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        RollingVendorSpendVarianceMaximumRangeRule rule = new RollingVendorSpendVarianceMaximumRangeRule(2.0, 53.9);
        RollingVendorSpendVariance item = RollingVendorSpendVariances.newRollingVendorSpendVariance("x", "y");
        item.setMaximum(55.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
