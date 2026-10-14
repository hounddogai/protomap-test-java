package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendRuleTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        VendorSpendRuleTaxRateRangeRule rule = new VendorSpendRuleTaxRateRangeRule(4.6, 2394.1);
        VendorSpendRule item = VendorSpendRules.newVendorSpendRule("x", "y");
        item.setTaxRate(2395.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
