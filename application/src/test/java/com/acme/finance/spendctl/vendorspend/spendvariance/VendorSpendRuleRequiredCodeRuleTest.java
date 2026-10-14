package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendRuleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        VendorSpendRuleRequiredCodeRule rule = new VendorSpendRuleRequiredCodeRule("vendor spend rule needs a value");
        VendorSpendRule item = VendorSpendRules.newVendorSpendRule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
