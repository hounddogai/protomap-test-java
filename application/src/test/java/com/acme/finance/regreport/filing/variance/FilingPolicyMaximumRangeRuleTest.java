package com.acme.finance.regreport.filing.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingPolicyMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        FilingPolicyMaximumRangeRule rule = new FilingPolicyMaximumRangeRule(7.9, 3693.2);
        FilingPolicy item = FilingPolicies.newFilingPolicy("x", "y");
        item.setMaximum(3694.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
