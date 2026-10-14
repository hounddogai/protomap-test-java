package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingVendorSpendVarianceCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        RollingVendorSpendVarianceCategoryLengthRule rule = new RollingVendorSpendVarianceCategoryLengthRule(3600);
        RollingVendorSpendVariance item = RollingVendorSpendVariances.newRollingVendorSpendVariance("x", "y");
        item.setCategory("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
