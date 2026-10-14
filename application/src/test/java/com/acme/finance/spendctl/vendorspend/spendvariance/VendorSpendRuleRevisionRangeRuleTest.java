package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendRuleRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        VendorSpendRuleRevisionRangeRule rule = new VendorSpendRuleRevisionRangeRule(16, 80);
        VendorSpendRule item = VendorSpendRules.newVendorSpendRule("x", "y");
        item.setRevision(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
