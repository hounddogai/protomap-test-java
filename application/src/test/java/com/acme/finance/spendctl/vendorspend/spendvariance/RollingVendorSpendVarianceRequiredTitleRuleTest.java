package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingVendorSpendVarianceRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RollingVendorSpendVarianceRequiredTitleRule rule = new RollingVendorSpendVarianceRequiredTitleRule("rolling vendor spend variance needs a value");
        RollingVendorSpendVariance item = RollingVendorSpendVariances.newRollingVendorSpendVariance("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
