package com.acme.finance.leasing.lease.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseTierInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        LeaseTierInterestRateRangeRule rule = new LeaseTierInterestRateRangeRule(4.6, 3399.6);
        LeaseTier item = LeaseTiers.newLeaseTier("x", "y");
        item.setInterestRate(3401.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
