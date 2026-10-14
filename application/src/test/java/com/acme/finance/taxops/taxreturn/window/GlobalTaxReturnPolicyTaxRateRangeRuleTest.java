package com.acme.finance.taxops.taxreturn.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalTaxReturnPolicyTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        GlobalTaxReturnPolicyTaxRateRangeRule rule = new GlobalTaxReturnPolicyTaxRateRangeRule(6.9, 3609.9);
        GlobalTaxReturnPolicy item = GlobalTaxReturnPolicies.newGlobalTaxReturnPolicy("x", "y");
        item.setTaxRate(3611.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
