package com.acme.finance.spendctl.vendorspend.spendmilestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendBaselineInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        VendorSpendBaselineInterestRateRangeRule rule = new VendorSpendBaselineInterestRateRangeRule(9.8, 2844.9);
        VendorSpendBaseline item = VendorSpendBaselines.newVendorSpendBaseline("x", "y");
        item.setInterestRate(2846.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
