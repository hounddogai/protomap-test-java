package com.acme.finance.revrec.deferral.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralAdjustmentInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        DeferralAdjustmentInterestRateRangeRule rule = new DeferralAdjustmentInterestRateRangeRule(1.4, 3680.9);
        DeferralAdjustment item = DeferralAdjustments.newDeferralAdjustment("x", "y");
        item.setInterestRate(3682.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
