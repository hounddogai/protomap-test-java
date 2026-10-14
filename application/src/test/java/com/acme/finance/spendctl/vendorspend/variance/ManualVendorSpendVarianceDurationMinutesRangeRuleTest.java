package com.acme.finance.spendctl.vendorspend.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualVendorSpendVarianceDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        ManualVendorSpendVarianceDurationMinutesRangeRule rule = new ManualVendorSpendVarianceDurationMinutesRangeRule(16, 32);
        ManualVendorSpendVariance item = ManualVendorSpendVariances.newManualVendorSpendVariance("x", "y");
        item.setDurationMinutes(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
