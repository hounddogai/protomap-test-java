package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalTargetWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        RenewalTargetWeightRangeRule rule = new RenewalTargetWeightRangeRule(4.8, 1747.4);
        RenewalTarget item = RenewalTargets.newRenewalTarget("x", "y");
        item.setWeight(1748.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
