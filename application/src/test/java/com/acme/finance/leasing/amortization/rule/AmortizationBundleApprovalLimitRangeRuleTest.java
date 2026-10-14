package com.acme.finance.leasing.amortization.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationBundleApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        AmortizationBundleApprovalLimitRangeRule rule = new AmortizationBundleApprovalLimitRangeRule(6.3, 1952.3);
        AmortizationBundle item = AmortizationBundles.newAmortizationBundle("x", "y");
        item.setApprovalLimit(1953.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
