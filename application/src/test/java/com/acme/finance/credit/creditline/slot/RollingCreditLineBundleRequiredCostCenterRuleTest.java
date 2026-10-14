package com.acme.finance.credit.creditline.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingCreditLineBundleRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        RollingCreditLineBundleRequiredCostCenterRule rule = new RollingCreditLineBundleRequiredCostCenterRule("rolling credit line bundle needs this field");
        RollingCreditLineBundle item = RollingCreditLineBundles.newRollingCreditLineBundle("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
