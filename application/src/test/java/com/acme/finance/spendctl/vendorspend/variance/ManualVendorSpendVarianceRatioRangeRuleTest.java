package com.acme.finance.spendctl.vendorspend.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualVendorSpendVarianceRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        ManualVendorSpendVarianceRatioRangeRule rule = new ManualVendorSpendVarianceRatioRangeRule(5.5, 3374.4);
        ManualVendorSpendVariance item = ManualVendorSpendVariances.newManualVendorSpendVariance("x", "y");
        item.setRatio(3375.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
