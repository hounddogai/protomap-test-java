package com.acme.finance.spendctl.vendorspend.spendmilestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendBaselineScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        VendorSpendBaselineScoreRangeRule rule = new VendorSpendBaselineScoreRangeRule(7.5, 1828.8);
        VendorSpendBaseline item = VendorSpendBaselines.newVendorSpendBaseline("x", "y");
        item.setScore(1830.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
